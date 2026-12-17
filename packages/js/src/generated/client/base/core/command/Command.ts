import type { Configuration } from '../../../../runtime';
import { CommandAPI } from '../../../../api/command/CommandAPI';
import type { EasingValue } from '../../../../models/easing/EasingValue';
import type { FlattenMode } from '../../../../models/keyframe/FlattenMode';
import type { StoryboardCommand } from '../../../../models/command/StoryboardCommand';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { CommandAlignCommandsOptions, CommandApplyBezierOptions, CommandApplyEasingOptions, CommandDuplicateCommandsOptions, CommandFilterCommandsOptions, CommandFlattenCommandsOptions, CommandMapCommandsOptions, CommandMergeCommandsOptions, CommandQuantizeCommandsOptions, CommandRandomizeCommandsOptions, CommandRemoveCommandsOptions, CommandReverseCommandsOptions, CommandScaleCommandsOptions, CommandSelectCommandsOptions, CommandSetEasingOptions, CommandShiftCommandsOptions, CommandSplitCommandsOptions, HelperOptions } from '../../../options';
import { isCommandAlignCommandsOptions, isCommandApplyBezierOptions, isCommandApplyEasingOptions, isCommandDuplicateCommandsOptions, isCommandFilterCommandsOptions, isCommandFlattenCommandsOptions, isCommandMapCommandsOptions, isCommandMergeCommandsOptions, isCommandQuantizeCommandsOptions, isCommandRandomizeCommandsOptions, isCommandRemoveCommandsOptions, isCommandReverseCommandsOptions, isCommandScaleCommandsOptions, isCommandSelectCommandsOptions, isCommandSetEasingOptions, isCommandShiftCommandsOptions, isCommandSplitCommandsOptions, isHelperOptions } from '../../../options';
import type { CommandEasing, CubicBezierEasingInput } from '../../../options';
import { isCommandEasing, normalizeCommandEasing } from '../../../options';

/**
 * The stateless osbClient `Command` base client.
 */
export abstract class Command {
    /** The stateless native bridge configuration resolved by the `Command` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Command` must be bound to a stateless native bridge.');
    }

    /** The generated `Command` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Command` must be bound to a stateless native bridge.');
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     *
     * @returns The command list aligned to the beat grid and value step
     */
    static async alignCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     *
     * @returns The command list aligned to the beat grid and value step
     */
    static async alignCommands(commands: StoryboardCommand[], beat: number | null): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     * @param offset The alignment offset.
     *
     * @returns The command list aligned to the beat grid and value step
     */
    static async alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     * @param offset The alignment offset.
     * @param subdivision The alignment subdivision.
     *
     * @returns The command list aligned to the beat grid and value step
     */
    static async alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null, subdivision: number | null): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     * @param offset The alignment offset.
     * @param subdivision The alignment subdivision.
     * @param valueStep The value quantization step.
     *
     * @returns The command list aligned to the beat grid and value step
     */
    static async alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null, subdivision: number | null, valueStep: number | null): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param options Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @returns The command list aligned to the beat grid and value step
     */
    static async alignCommands(options: CommandAlignCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param options Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @returns The command list aligned to the beat grid and value step
     */
    static async alignCommands(optionsOrCommands?: CommandAlignCommandsOptions | StoryboardCommand[], beat?: number | null, offset?: number | null, subdivision?: number | null, valueStep?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandAlignCommandsOptions = isCommandAlignCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, beat: beat, offset: offset, subdivision: subdivision, valueStep: valueStep } as CommandAlignCommandsOptions);
        return (await new CommandAPI(this.configuration).alignCommands(options)).value;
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
     * @returns The command list re-eased with the cubic-bezier curve
     */
    static async applyBezier(commands: StoryboardCommand[], kind: StoryboardCommandKind, x1: number, x2: number, y1: number, y2: number): Promise<StoryboardCommand[]>;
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
     * @returns The command list re-eased with the cubic-bezier curve
     */
    static async applyBezier(commands: StoryboardCommand[], kind: StoryboardCommandKind, x1: number, x2: number, y1: number, y2: number, samples: number | null): Promise<StoryboardCommand[]>;
    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param options Re-ease command spans using a cubic-bezier control curve.
     *
     * @returns The command list re-eased with the cubic-bezier curve
     */
    static async applyBezier(options: CommandApplyBezierOptions): Promise<StoryboardCommand[]>;
    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param options Re-ease command spans using a cubic-bezier control curve.
     *
     * @returns The command list re-eased with the cubic-bezier curve
     */
    static async applyBezier(optionsOrCommands?: CommandApplyBezierOptions | StoryboardCommand[], kind?: StoryboardCommandKind, x1?: number, x2?: number, y1?: number, y2?: number, samples?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandApplyBezierOptions = isCommandApplyBezierOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, kind: kind, x1: x1, x2: x2, y1: y1, y2: y2, samples: samples } as CommandApplyBezierOptions);
        return (await new CommandAPI(this.configuration).applyBezier(options)).value;
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     * @param kind The command kind.
     *
     * @returns The command list re-eased across the requested spans
     */
    static async applyEasing(commands: StoryboardCommand[], easing: CommandEasing, kind: StoryboardCommandKind): Promise<StoryboardCommand[]>;
    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     * @param kind The command kind.
     * @param samples The sample count.
     *
     * @returns The command list re-eased across the requested spans
     */
    static async applyEasing(commands: StoryboardCommand[], easing: CommandEasing, kind: StoryboardCommandKind, samples: number | null): Promise<StoryboardCommand[]>;
    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param options Re-ease command spans using the requested easing function.
     *
     * @returns The command list re-eased across the requested spans
     */
    static async applyEasing(options: CommandApplyEasingOptions): Promise<StoryboardCommand[]>;
    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param options Re-ease command spans using the requested easing function.
     *
     * @returns The command list re-eased across the requested spans
     */
    static async applyEasing(optionsOrCommands?: CommandApplyEasingOptions | StoryboardCommand[], easing?: CommandEasing, kind?: StoryboardCommandKind, samples?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandApplyEasingOptions = isCommandApplyEasingOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, easing: easing, kind: kind, samples: samples } as CommandApplyEasingOptions);
        return (await new CommandAPI(this.configuration).applyEasing(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['applyEasing']>[0])).value;
    }

    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The transformed command list
     */
    static async call(name: string): Promise<StoryboardCommand[]>;
    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The transformed command list
     */
    static async call(name: string, input: unknown): Promise<StoryboardCommand[]>;
    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    static async call(options: HelperOptions): Promise<StoryboardCommand[]>;
    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    static async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<StoryboardCommand[]> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await new CommandAPI(this.configuration).call(options)).value;
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     *
     * @returns The command list with duplicated copies appended
     */
    static async duplicateCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param count The duplication count.
     *
     * @returns The command list with duplicated copies appended
     */
    static async duplicateCommands(commands: StoryboardCommand[], count: number | null): Promise<StoryboardCommand[]>;
    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param count The duplication count.
     * @param offset The duplication time offset.
     *
     * @returns The command list with duplicated copies appended
     */
    static async duplicateCommands(commands: StoryboardCommand[], count: number | null, offset: number | null): Promise<StoryboardCommand[]>;
    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param options Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @returns The command list with duplicated copies appended
     */
    static async duplicateCommands(options: CommandDuplicateCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param options Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @returns The command list with duplicated copies appended
     */
    static async duplicateCommands(optionsOrCommands?: CommandDuplicateCommandsOptions | StoryboardCommand[], count?: number | null, offset?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandDuplicateCommandsOptions = isCommandDuplicateCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, count: count, offset: offset } as CommandDuplicateCommandsOptions);
        return (await new CommandAPI(this.configuration).duplicateCommands(options)).value;
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     *
     * @returns The command list after filtering matches
     */
    static async filterCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     *
     * @returns The command list after filtering matches
     */
    static async filterCommands(commands: StoryboardCommand[], end: number | null): Promise<StoryboardCommand[]>;
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     *
     * @returns The command list after filtering matches
     */
    static async filterCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): Promise<StoryboardCommand[]>;
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     * @param start The range start.
     *
     * @returns The command list after filtering matches
     */
    static async filterCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): Promise<StoryboardCommand[]>;
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param options Keep only commands matching the kind or time range.
     *
     * @returns The command list after filtering matches
     */
    static async filterCommands(options: CommandFilterCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param options Keep only commands matching the kind or time range.
     *
     * @returns The command list after filtering matches
     */
    static async filterCommands(optionsOrCommands?: CommandFilterCommandsOptions | StoryboardCommand[], end?: number | null, kind?: StoryboardCommandKind | null, start?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandFilterCommandsOptions = isCommandFilterCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, end: end, kind: kind, start: start } as CommandFilterCommandsOptions);
        return (await new CommandAPI(this.configuration).filterCommands(options)).value;
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     *
     * @returns The commands flattened to a constant value or mode
     */
    static async flattenCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param kind A command kind filter.
     *
     * @returns The commands flattened to a constant value or mode
     */
    static async flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null): Promise<StoryboardCommand[]>;
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param kind A command kind filter.
     * @param mode The flatten mode.
     *
     * @returns The commands flattened to a constant value or mode
     */
    static async flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null, mode: FlattenMode | null): Promise<StoryboardCommand[]>;
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param kind A command kind filter.
     * @param mode The flatten mode.
     * @param value The constant value when `mode` is `value`.
     *
     * @returns The commands flattened to a constant value or mode
     */
    static async flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null, mode: FlattenMode | null, value: number | null): Promise<StoryboardCommand[]>;
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param options Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @returns The commands flattened to a constant value or mode
     */
    static async flattenCommands(options: CommandFlattenCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param options Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @returns The commands flattened to a constant value or mode
     */
    static async flattenCommands(optionsOrCommands?: CommandFlattenCommandsOptions | StoryboardCommand[], kind?: StoryboardCommandKind | null, mode?: FlattenMode | null, value?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandFlattenCommandsOptions = isCommandFlattenCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, kind: kind, mode: mode, value: value } as CommandFlattenCommandsOptions);
        return (await new CommandAPI(this.configuration).flattenCommands(options)).value;
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     *
     * @returns The command list with scalar values mapped
     */
    static async mapCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param valueOffset The value offset.
     *
     * @returns The command list with scalar values mapped
     */
    static async mapCommands(commands: StoryboardCommand[], valueOffset: number | null): Promise<StoryboardCommand[]>;
    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param valueOffset The value offset.
     * @param valueScale The value scale.
     *
     * @returns The command list with scalar values mapped
     */
    static async mapCommands(commands: StoryboardCommand[], valueOffset: number | null, valueScale: number | null): Promise<StoryboardCommand[]>;
    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param options Map scalar command values through a scale and offset transform.
     *
     * @returns The command list with scalar values mapped
     */
    static async mapCommands(options: CommandMapCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param options Map scalar command values through a scale and offset transform.
     *
     * @returns The command list with scalar values mapped
     */
    static async mapCommands(optionsOrCommands?: CommandMapCommandsOptions | StoryboardCommand[], valueOffset?: number | null, valueScale?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandMapCommandsOptions = isCommandMapCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, valueOffset: valueOffset, valueScale: valueScale } as CommandMapCommandsOptions);
        return (await new CommandAPI(this.configuration).mapCommands(options)).value;
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     *
     * @returns The command list with adjacent compatible commands merged
     */
    static async mergeCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param tolerance The merge tolerance.
     *
     * @returns The command list with adjacent compatible commands merged
     */
    static async mergeCommands(commands: StoryboardCommand[], tolerance: number | null): Promise<StoryboardCommand[]>;
    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param options Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @returns The command list with adjacent compatible commands merged
     */
    static async mergeCommands(options: CommandMergeCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param options Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @returns The command list with adjacent compatible commands merged
     */
    static async mergeCommands(optionsOrCommands?: CommandMergeCommandsOptions | StoryboardCommand[], tolerance?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandMergeCommandsOptions = isCommandMergeCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, tolerance: tolerance } as CommandMergeCommandsOptions);
        return (await new CommandAPI(this.configuration).mergeCommands(options)).value;
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     *
     * @returns The command list quantized in time and value
     */
    static async quantizeCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param timeStep The time quantization step.
     *
     * @returns The command list quantized in time and value
     */
    static async quantizeCommands(commands: StoryboardCommand[], timeStep: number | null): Promise<StoryboardCommand[]>;
    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param timeStep The time quantization step.
     * @param valueStep The value quantization step.
     *
     * @returns The command list quantized in time and value
     */
    static async quantizeCommands(commands: StoryboardCommand[], timeStep: number | null, valueStep: number | null): Promise<StoryboardCommand[]>;
    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param options Round command times and scalar values to the requested steps.
     *
     * @returns The command list quantized in time and value
     */
    static async quantizeCommands(options: CommandQuantizeCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param options Round command times and scalar values to the requested steps.
     *
     * @returns The command list quantized in time and value
     */
    static async quantizeCommands(optionsOrCommands?: CommandQuantizeCommandsOptions | StoryboardCommand[], timeStep?: number | null, valueStep?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandQuantizeCommandsOptions = isCommandQuantizeCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, timeStep: timeStep, valueStep: valueStep } as CommandQuantizeCommandsOptions);
        return (await new CommandAPI(this.configuration).quantizeCommands(options)).value;
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     *
     * @returns The command list with seeded value jitter applied
     */
    static async randomizeCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param max The randomization maximum.
     *
     * @returns The command list with seeded value jitter applied
     */
    static async randomizeCommands(commands: StoryboardCommand[], max: number | null): Promise<StoryboardCommand[]>;
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @returns The command list with seeded value jitter applied
     */
    static async randomizeCommands(commands: StoryboardCommand[], max: number | null, min: number | null): Promise<StoryboardCommand[]>;
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param seed The deterministic randomization seed.
     *
     * @returns The command list with seeded value jitter applied
     */
    static async randomizeCommands(commands: StoryboardCommand[], max: number | null, min: number | null, seed: number | null): Promise<StoryboardCommand[]>;
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param options Add seeded jitter to command endpoint values within a range.
     *
     * @returns The command list with seeded value jitter applied
     */
    static async randomizeCommands(options: CommandRandomizeCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param options Add seeded jitter to command endpoint values within a range.
     *
     * @returns The command list with seeded value jitter applied
     */
    static async randomizeCommands(optionsOrCommands?: CommandRandomizeCommandsOptions | StoryboardCommand[], max?: number | null, min?: number | null, seed?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandRandomizeCommandsOptions = isCommandRandomizeCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, max: max, min: min, seed: seed } as CommandRandomizeCommandsOptions);
        return (await new CommandAPI(this.configuration).randomizeCommands(options)).value;
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     *
     * @returns The command list with matching commands removed
     */
    static async removeCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     *
     * @returns The command list with matching commands removed
     */
    static async removeCommands(commands: StoryboardCommand[], end: number | null): Promise<StoryboardCommand[]>;
    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     *
     * @returns The command list with matching commands removed
     */
    static async removeCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): Promise<StoryboardCommand[]>;
    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     * @param start The range start.
     *
     * @returns The command list with matching commands removed
     */
    static async removeCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): Promise<StoryboardCommand[]>;
    /**
     * Remove commands matching the kind or time range.
     *
     * @param options Remove commands matching the kind or time range.
     *
     * @returns The command list with matching commands removed
     */
    static async removeCommands(options: CommandRemoveCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Remove commands matching the kind or time range.
     *
     * @param options Remove commands matching the kind or time range.
     *
     * @returns The command list with matching commands removed
     */
    static async removeCommands(optionsOrCommands?: CommandRemoveCommandsOptions | StoryboardCommand[], end?: number | null, kind?: StoryboardCommandKind | null, start?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandRemoveCommandsOptions = isCommandRemoveCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, end: end, kind: kind, start: start } as CommandRemoveCommandsOptions);
        return (await new CommandAPI(this.configuration).removeCommands(options)).value;
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param start The range start.
     *
     * @returns The reversed command list
     */
    static async reverseCommands(commands: StoryboardCommand[], end: number, start: number): Promise<StoryboardCommand[]>;
    /**
     * Reverse command order and values in time about a span.
     *
     * @param options Reverse command order and values in time about a span.
     *
     * @returns The reversed command list
     */
    static async reverseCommands(options: CommandReverseCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Reverse command order and values in time about a span.
     *
     * @param options Reverse command order and values in time about a span.
     *
     * @returns The reversed command list
     */
    static async reverseCommands(optionsOrCommands?: CommandReverseCommandsOptions | StoryboardCommand[], end?: number, start?: number): Promise<StoryboardCommand[]> {
        const options: CommandReverseCommandsOptions = isCommandReverseCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, end: end, start: start } as CommandReverseCommandsOptions);
        return (await new CommandAPI(this.configuration).reverseCommands(options)).value;
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param factor The scaling factor.
     *
     * @returns The commands with times scaled around the anchor
     */
    static async scaleCommands(commands: StoryboardCommand[], factor: number): Promise<StoryboardCommand[]>;
    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param factor The scaling factor.
     * @param anchor The scaling anchor time.
     *
     * @returns The commands with times scaled around the anchor
     */
    static async scaleCommands(commands: StoryboardCommand[], factor: number, anchor: number | null): Promise<StoryboardCommand[]>;
    /**
     * Scale command times about an anchor by a factor.
     *
     * @param options Scale command times about an anchor by a factor.
     *
     * @returns The commands with times scaled around the anchor
     */
    static async scaleCommands(options: CommandScaleCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Scale command times about an anchor by a factor.
     *
     * @param options Scale command times about an anchor by a factor.
     *
     * @returns The commands with times scaled around the anchor
     */
    static async scaleCommands(optionsOrCommands?: CommandScaleCommandsOptions | StoryboardCommand[], factor?: number, anchor?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandScaleCommandsOptions = isCommandScaleCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, factor: factor, anchor: anchor } as CommandScaleCommandsOptions);
        return (await new CommandAPI(this.configuration).scaleCommands(options)).value;
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     *
     * @returns The commands matching the kind and time filter
     */
    static async selectCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param end The range end.
     *
     * @returns The commands matching the kind and time filter
     */
    static async selectCommands(commands: StoryboardCommand[], end: number | null): Promise<StoryboardCommand[]>;
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     *
     * @returns The commands matching the kind and time filter
     */
    static async selectCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): Promise<StoryboardCommand[]>;
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     * @param start The range start.
     *
     * @returns The commands matching the kind and time filter
     */
    static async selectCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): Promise<StoryboardCommand[]>;
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param options Select commands matching a kind and/or time range without mutating the input.
     *
     * @returns The commands matching the kind and time filter
     */
    static async selectCommands(options: CommandSelectCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param options Select commands matching a kind and/or time range without mutating the input.
     *
     * @returns The commands matching the kind and time filter
     */
    static async selectCommands(optionsOrCommands?: CommandSelectCommandsOptions | StoryboardCommand[], end?: number | null, kind?: StoryboardCommandKind | null, start?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandSelectCommandsOptions = isCommandSelectCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, end: end, kind: kind, start: start } as CommandSelectCommandsOptions);
        return (await new CommandAPI(this.configuration).selectCommands(options)).value;
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     *
     * @returns The command list with the easing updated
     */
    static async setEasing(commands: StoryboardCommand[], easing: CommandEasing): Promise<StoryboardCommand[]>;
    /**
     * Set the easing function on every command in the set.
     *
     * @param options Set the easing function on every command in the set.
     *
     * @returns The command list with the easing updated
     */
    static async setEasing(options: CommandSetEasingOptions): Promise<StoryboardCommand[]>;
    /**
     * Set the easing function on every command in the set.
     *
     * @param options Set the easing function on every command in the set.
     *
     * @returns The command list with the easing updated
     */
    static async setEasing(optionsOrCommands?: CommandSetEasingOptions | StoryboardCommand[], easing?: CommandEasing): Promise<StoryboardCommand[]> {
        const options: CommandSetEasingOptions = isCommandSetEasingOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, easing: easing } as CommandSetEasingOptions);
        return (await new CommandAPI(this.configuration).setEasing(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['setEasing']>[0])).value;
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param delta The shift delta.
     *
     * @returns The commands with start and end times shifted
     */
    static async shiftCommands(commands: StoryboardCommand[], delta: number): Promise<StoryboardCommand[]>;
    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param options Shift every command's start and end time by a delta in milliseconds.
     *
     * @returns The commands with start and end times shifted
     */
    static async shiftCommands(options: CommandShiftCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param options Shift every command's start and end time by a delta in milliseconds.
     *
     * @returns The commands with start and end times shifted
     */
    static async shiftCommands(optionsOrCommands?: CommandShiftCommandsOptions | StoryboardCommand[], delta?: number): Promise<StoryboardCommand[]> {
        const options: CommandShiftCommandsOptions = isCommandShiftCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, delta: delta } as CommandShiftCommandsOptions);
        return (await new CommandAPI(this.configuration).shiftCommands(options)).value;
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param at The split time.
     * @param commands The input commands.
     *
     * @returns The command list split at the requested time
     */
    static async splitCommands(at: number, commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param options Split commands spanning a time into two linear pieces.
     *
     * @returns The command list split at the requested time
     */
    static async splitCommands(options: CommandSplitCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param options Split commands spanning a time into two linear pieces.
     *
     * @returns The command list split at the requested time
     */
    static async splitCommands(optionsOrAt?: CommandSplitCommandsOptions | number, commands?: StoryboardCommand[]): Promise<StoryboardCommand[]> {
        const options: CommandSplitCommandsOptions = isCommandSplitCommandsOptions(optionsOrAt)
            ? optionsOrAt
            : ({ at: optionsOrAt, commands: commands } as CommandSplitCommandsOptions);
        return (await new CommandAPI(this.configuration).splitCommands(options)).value;
    }
}
