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
 * The clean `Command` client.
 */
public final class Command {
    private final CommandAPI api;

    public Command(CommandAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Command;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.alignCommands helper result
     */
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object alignCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return alignCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.applyBezier helper result
     */
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyBezier(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return applyBezier(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.applyEasing helper result
     */
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object applyEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return applyEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The command helper result
     */
    public Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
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
     * A motion-graphics helper call: a helper `name` plus its input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.duplicateCommands helper result
     */
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object duplicateCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return duplicateCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.filterCommands helper result
     */
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object filterCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return filterCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.flattenCommands helper result
     */
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object flattenCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return flattenCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.mapCommands helper result
     */
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mapCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return mapCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.mergeCommands helper result
     */
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object mergeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return mergeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.quantizeCommands helper result
     */
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object quantizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return quantizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.randomizeCommands helper result
     */
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object randomizeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return randomizeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.removeCommands helper result
     */
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object removeCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return removeCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.reverseCommands helper result
     */
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object reverseCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return reverseCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.scaleCommands helper result
     */
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object scaleCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return scaleCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.selectCommands helper result
     */
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object selectCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return selectCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.setEasing helper result
     */
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object setEasing(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return setEasing(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.shiftCommands helper result
     */
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object shiftCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return shiftCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).build());
    }

    /**
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param mode The flatten mode.
     * @param offset The duplication time offset.
     * @param samples The easing sample count.
     * @param seed The randomization seed.
     *
     * @return The Command.splitCommands helper result
     */
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).build());
    }

    /**
     * A 2D command helper's typed input.
     *
     * @param commands The input commands.
     * @param anchor The scaling anchor time.
     * @param at The split time.
     * @param beat The alignment beat duration.
     * @param count The duplication count.
     * @param delta The shift delta.
     * @param easing The easing function.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param kind A command kind filter or target.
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
    public Object splitCommands(List<StoryboardCommand> commands, Double anchor, Double at, Double beat, Integer count, Double delta, Easing easing, Double end, Double factor, StoryboardCommandKind kind, Double max, Double min, String mode, Double offset, Integer samples, Integer seed, Double start, Integer subdivision, Double timeStep, Double tolerance, Double valueOffset, Double valueScale, Double valueStep, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return splitCommands(CommandHelperOptions.builder().commands(commands).anchor(anchor).at(at).beat(beat).count(count).delta(delta).easing(easing).end(end).factor(factor).kind(kind).max(max).min(min).mode(mode).offset(offset).samples(samples).seed(seed).start(start).subdivision(subdivision).timeStep(timeStep).tolerance(tolerance).valueOffset(valueOffset).valueScale(valueScale).valueStep(valueStep).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * A 2D command helper's typed input.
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
