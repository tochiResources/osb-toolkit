package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.CommandAPI;
import moe.tochi.osbtk.model.CommandHelperRequest;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.client.CommandHelperOptions;
import moe.tochi.osbtk.client.HelperOptions;
import java.util.List;

/**
 * The OsbClient `Command` client.
 */
public final class Command {
    private final CommandAPI api;

    /**
     * Creates a Command OsbClient.
     *
     * @param api the Command API
     */
    public Command(CommandAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Command` client.
     *
     * @param value the value to test
     * @return true when the value is a `Command` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Command;
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(CommandHelperOptions options) throws ApiException {
        return api.alignCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(CommandHelperOptions options) throws ApiException {
        return api.applyBezier(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(CommandHelperOptions options) throws ApiException {
        return api.applyEasing(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The command helper result
     */
    public Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The command helper result
     */
    public Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The command helper result
     */
    public Object call(HelperOptions options) throws ApiException {
        return api.call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(CommandHelperOptions options) throws ApiException {
        return api.duplicateCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(CommandHelperOptions options) throws ApiException {
        return api.filterCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(CommandHelperOptions options) throws ApiException {
        return api.flattenCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(CommandHelperOptions options) throws ApiException {
        return api.mapCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(CommandHelperOptions options) throws ApiException {
        return api.mergeCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(CommandHelperOptions options) throws ApiException {
        return api.quantizeCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(CommandHelperOptions options) throws ApiException {
        return api.randomizeCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(CommandHelperOptions options) throws ApiException {
        return api.removeCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(CommandHelperOptions options) throws ApiException {
        return api.reverseCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(CommandHelperOptions options) throws ApiException {
        return api.scaleCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(CommandHelperOptions options) throws ApiException {
        return api.selectCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(CommandHelperOptions options) throws ApiException {
        return api.setEasing(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(CommandHelperOptions options) throws ApiException {
        return api.shiftCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The `easing` value.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     * @param start The range start time.
     * @param subdivision The alignment subdivision.
     * @param timeStep The quantize time step.
     * @param tolerance The merge tolerance.
     * @param valueOffset The value offset for mapCommands.
     * @param valueScale The value scale for mapCommands.
     * @param valueStep The alignment/quantize value step.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Long seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param options A 2D command helper's typed input.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(CommandHelperOptions options) throws ApiException {
        return api.splitCommands(new CommandHelperRequest()
            .anchor(options.anchor)
            .at(options.at)
            .beat(options.beat)
            .commands(options.commands)
            .count(options.count)
            .delta(options.delta)
            .easing(options.easing)
            .end(options.end)
            .factor(options.factor)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .mode(options.mode)
            .offset(options.offset)
            .samples(options.samples)
            .seed(options.seed)
            .start(options.start)
            .subdivision(options.subdivision)
            .timeStep(options.timeStep)
            .tolerance(options.tolerance)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)
            .valueStep(options.valueStep)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }
}
