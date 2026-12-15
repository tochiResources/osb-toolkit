import { CommandAPI } from '../../api/CommandAPI';
import type { Easing } from '../../models/Easing';
import type { StoryboardCommand } from '../../models/StoryboardCommand';
import type { StoryboardCommandKind } from '../../models/StoryboardCommandKind';
import type { CommandAlignCommandsOptions, CommandApplyBezierOptions, CommandApplyEasingOptions, CommandDuplicateCommandsOptions, CommandFilterCommandsOptions, CommandFlattenCommandsOptions, CommandMapCommandsOptions, CommandMergeCommandsOptions, CommandQuantizeCommandsOptions, CommandRandomizeCommandsOptions, CommandRemoveCommandsOptions, CommandReverseCommandsOptions, CommandScaleCommandsOptions, CommandSelectCommandsOptions, CommandSetEasingOptions, CommandShiftCommandsOptions, CommandSplitCommandsOptions, HelperOptions } from '../options';
import { isCommandAlignCommandsOptions, isCommandApplyBezierOptions, isCommandApplyEasingOptions, isCommandDuplicateCommandsOptions, isCommandFilterCommandsOptions, isCommandFlattenCommandsOptions, isCommandMapCommandsOptions, isCommandMergeCommandsOptions, isCommandQuantizeCommandsOptions, isCommandRandomizeCommandsOptions, isCommandRemoveCommandsOptions, isCommandReverseCommandsOptions, isCommandScaleCommandsOptions, isCommandSelectCommandsOptions, isCommandSetEasingOptions, isCommandShiftCommandsOptions, isCommandSplitCommandsOptions, isHelperOptions } from '../options';

/**
 * The osbClient `Command` client.
 */
export class Command {
    /**
     * Creates a new `Command` client.
     */
    constructor(private readonly api: CommandAPI) {}

    /**
     * Returns whether `value` is a `Command` instance.
     */
    static instanceOf(value: unknown): value is Command {
        return value instanceof Command;
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     *
     * @returns The Command.alignCommands helper result
     */
    async alignCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     *
     * @returns The Command.alignCommands helper result
     */
    async alignCommands(commands: StoryboardCommand[], beat: number | null): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     * @param offset The alignment offset.
     *
     * @returns The Command.alignCommands helper result
     */
    async alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     * @param offset The alignment offset.
     * @param subdivision The alignment subdivision.
     *
     * @returns The Command.alignCommands helper result
     */
    async alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null, subdivision: number | null): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     * @param offset The alignment offset.
     * @param subdivision The alignment subdivision.
     * @param valueStep The value quantization step.
     *
     * @returns The Command.alignCommands helper result
     */
    async alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null, subdivision: number | null, valueStep: number | null): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param options A `Command.alignCommands` request.
     *
     * @returns The Command.alignCommands helper result
     */
    async alignCommands(options: CommandAlignCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param options A `Command.alignCommands` request.
     *
     * @returns The Command.alignCommands helper result
     */
    async alignCommands(optionsOrCommands?: CommandAlignCommandsOptions | StoryboardCommand[], beat?: number | null, offset?: number | null, subdivision?: number | null, valueStep?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandAlignCommandsOptions = isCommandAlignCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, beat: beat, offset: offset, subdivision: subdivision, valueStep: valueStep } as CommandAlignCommandsOptions);
        return (await this.api.alignCommands(options)).value;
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
     * @returns The Command.applyBezier helper result
     */
    async applyBezier(commands: StoryboardCommand[], kind: StoryboardCommandKind, x1: number, x2: number, y1: number, y2: number): Promise<StoryboardCommand[]>;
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
     * @returns The Command.applyBezier helper result
     */
    async applyBezier(commands: StoryboardCommand[], kind: StoryboardCommandKind, x1: number, x2: number, y1: number, y2: number, samples: number | null): Promise<StoryboardCommand[]>;
    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param options A `Command.applyBezier` request.
     *
     * @returns The Command.applyBezier helper result
     */
    async applyBezier(options: CommandApplyBezierOptions): Promise<StoryboardCommand[]>;
    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param options A `Command.applyBezier` request.
     *
     * @returns The Command.applyBezier helper result
     */
    async applyBezier(optionsOrCommands?: CommandApplyBezierOptions | StoryboardCommand[], kind?: StoryboardCommandKind, x1?: number, x2?: number, y1?: number, y2?: number, samples?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandApplyBezierOptions = isCommandApplyBezierOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, kind: kind, x1: x1, x2: x2, y1: y1, y2: y2, samples: samples } as CommandApplyBezierOptions);
        return (await this.api.applyBezier(options)).value;
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     * @param kind The command kind.
     *
     * @returns The Command.applyEasing helper result
     */
    async applyEasing(commands: StoryboardCommand[], easing: Easing, kind: StoryboardCommandKind): Promise<StoryboardCommand[]>;
    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     * @param kind The command kind.
     * @param samples The sample count.
     *
     * @returns The Command.applyEasing helper result
     */
    async applyEasing(commands: StoryboardCommand[], easing: Easing, kind: StoryboardCommandKind, samples: number | null): Promise<StoryboardCommand[]>;
    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param options A `Command.applyEasing` request.
     *
     * @returns The Command.applyEasing helper result
     */
    async applyEasing(options: CommandApplyEasingOptions): Promise<StoryboardCommand[]>;
    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param options A `Command.applyEasing` request.
     *
     * @returns The Command.applyEasing helper result
     */
    async applyEasing(optionsOrCommands?: CommandApplyEasingOptions | StoryboardCommand[], easing?: Easing, kind?: StoryboardCommandKind, samples?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandApplyEasingOptions = isCommandApplyEasingOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, easing: easing, kind: kind, samples: samples } as CommandApplyEasingOptions);
        return (await this.api.applyEasing(options)).value;
    }

    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The command helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The command helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The command helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The command helper result
     */
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     *
     * @returns The Command.duplicateCommands helper result
     */
    async duplicateCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param count The duplication count.
     *
     * @returns The Command.duplicateCommands helper result
     */
    async duplicateCommands(commands: StoryboardCommand[], count: number | null): Promise<StoryboardCommand[]>;
    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param count The duplication count.
     * @param offset The duplication time offset.
     *
     * @returns The Command.duplicateCommands helper result
     */
    async duplicateCommands(commands: StoryboardCommand[], count: number | null, offset: number | null): Promise<StoryboardCommand[]>;
    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param options A `Command.duplicateCommands` request.
     *
     * @returns The Command.duplicateCommands helper result
     */
    async duplicateCommands(options: CommandDuplicateCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param options A `Command.duplicateCommands` request.
     *
     * @returns The Command.duplicateCommands helper result
     */
    async duplicateCommands(optionsOrCommands?: CommandDuplicateCommandsOptions | StoryboardCommand[], count?: number | null, offset?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandDuplicateCommandsOptions = isCommandDuplicateCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, count: count, offset: offset } as CommandDuplicateCommandsOptions);
        return (await this.api.duplicateCommands(options)).value;
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     *
     * @returns The Command.filterCommands helper result
     */
    async filterCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     *
     * @returns The Command.filterCommands helper result
     */
    async filterCommands(commands: StoryboardCommand[], end: number | null): Promise<StoryboardCommand[]>;
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind The `kind` value.
     *
     * @returns The Command.filterCommands helper result
     */
    async filterCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): Promise<StoryboardCommand[]>;
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind The `kind` value.
     * @param start The range start.
     *
     * @returns The Command.filterCommands helper result
     */
    async filterCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): Promise<StoryboardCommand[]>;
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param options A `Command.filterCommands` request.
     *
     * @returns The Command.filterCommands helper result
     */
    async filterCommands(options: CommandFilterCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param options A `Command.filterCommands` request.
     *
     * @returns The Command.filterCommands helper result
     */
    async filterCommands(optionsOrCommands?: CommandFilterCommandsOptions | StoryboardCommand[], end?: number | null, kind?: StoryboardCommandKind | null, start?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandFilterCommandsOptions = isCommandFilterCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, end: end, kind: kind, start: start } as CommandFilterCommandsOptions);
        return (await this.api.filterCommands(options)).value;
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     *
     * @returns The Command.flattenCommands helper result
     */
    async flattenCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param kind The `kind` value.
     *
     * @returns The Command.flattenCommands helper result
     */
    async flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null): Promise<StoryboardCommand[]>;
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param kind The `kind` value.
     * @param mode The flatten mode.
     *
     * @returns The Command.flattenCommands helper result
     */
    async flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null, mode: string | null): Promise<StoryboardCommand[]>;
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param kind The `kind` value.
     * @param mode The flatten mode.
     * @param value The constant value when `mode` is `value`.
     *
     * @returns The Command.flattenCommands helper result
     */
    async flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null, mode: string | null, value: number | null): Promise<StoryboardCommand[]>;
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param options A `Command.flattenCommands` request.
     *
     * @returns The Command.flattenCommands helper result
     */
    async flattenCommands(options: CommandFlattenCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param options A `Command.flattenCommands` request.
     *
     * @returns The Command.flattenCommands helper result
     */
    async flattenCommands(optionsOrCommands?: CommandFlattenCommandsOptions | StoryboardCommand[], kind?: StoryboardCommandKind | null, mode?: string | null, value?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandFlattenCommandsOptions = isCommandFlattenCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, kind: kind, mode: mode, value: value } as CommandFlattenCommandsOptions);
        return (await this.api.flattenCommands(options)).value;
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     *
     * @returns The Command.mapCommands helper result
     */
    async mapCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param valueOffset The value offset.
     *
     * @returns The Command.mapCommands helper result
     */
    async mapCommands(commands: StoryboardCommand[], valueOffset: number | null): Promise<StoryboardCommand[]>;
    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param valueOffset The value offset.
     * @param valueScale The value scale.
     *
     * @returns The Command.mapCommands helper result
     */
    async mapCommands(commands: StoryboardCommand[], valueOffset: number | null, valueScale: number | null): Promise<StoryboardCommand[]>;
    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param options A `Command.mapCommands` request.
     *
     * @returns The Command.mapCommands helper result
     */
    async mapCommands(options: CommandMapCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param options A `Command.mapCommands` request.
     *
     * @returns The Command.mapCommands helper result
     */
    async mapCommands(optionsOrCommands?: CommandMapCommandsOptions | StoryboardCommand[], valueOffset?: number | null, valueScale?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandMapCommandsOptions = isCommandMapCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, valueOffset: valueOffset, valueScale: valueScale } as CommandMapCommandsOptions);
        return (await this.api.mapCommands(options)).value;
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     *
     * @returns The Command.mergeCommands helper result
     */
    async mergeCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param tolerance The merge tolerance.
     *
     * @returns The Command.mergeCommands helper result
     */
    async mergeCommands(commands: StoryboardCommand[], tolerance: number | null): Promise<StoryboardCommand[]>;
    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param options A `Command.mergeCommands` request.
     *
     * @returns The Command.mergeCommands helper result
     */
    async mergeCommands(options: CommandMergeCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param options A `Command.mergeCommands` request.
     *
     * @returns The Command.mergeCommands helper result
     */
    async mergeCommands(optionsOrCommands?: CommandMergeCommandsOptions | StoryboardCommand[], tolerance?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandMergeCommandsOptions = isCommandMergeCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, tolerance: tolerance } as CommandMergeCommandsOptions);
        return (await this.api.mergeCommands(options)).value;
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     *
     * @returns The Command.quantizeCommands helper result
     */
    async quantizeCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param timeStep The time quantization step.
     *
     * @returns The Command.quantizeCommands helper result
     */
    async quantizeCommands(commands: StoryboardCommand[], timeStep: number | null): Promise<StoryboardCommand[]>;
    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param timeStep The time quantization step.
     * @param valueStep The value quantization step.
     *
     * @returns The Command.quantizeCommands helper result
     */
    async quantizeCommands(commands: StoryboardCommand[], timeStep: number | null, valueStep: number | null): Promise<StoryboardCommand[]>;
    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param options A `Command.quantizeCommands` request.
     *
     * @returns The Command.quantizeCommands helper result
     */
    async quantizeCommands(options: CommandQuantizeCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param options A `Command.quantizeCommands` request.
     *
     * @returns The Command.quantizeCommands helper result
     */
    async quantizeCommands(optionsOrCommands?: CommandQuantizeCommandsOptions | StoryboardCommand[], timeStep?: number | null, valueStep?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandQuantizeCommandsOptions = isCommandQuantizeCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, timeStep: timeStep, valueStep: valueStep } as CommandQuantizeCommandsOptions);
        return (await this.api.quantizeCommands(options)).value;
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     *
     * @returns The Command.randomizeCommands helper result
     */
    async randomizeCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param max The randomization maximum.
     *
     * @returns The Command.randomizeCommands helper result
     */
    async randomizeCommands(commands: StoryboardCommand[], max: number | null): Promise<StoryboardCommand[]>;
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @returns The Command.randomizeCommands helper result
     */
    async randomizeCommands(commands: StoryboardCommand[], max: number | null, min: number | null): Promise<StoryboardCommand[]>;
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param seed The deterministic randomization seed.
     *
     * @returns The Command.randomizeCommands helper result
     */
    async randomizeCommands(commands: StoryboardCommand[], max: number | null, min: number | null, seed: number | null): Promise<StoryboardCommand[]>;
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param options A `Command.randomizeCommands` request.
     *
     * @returns The Command.randomizeCommands helper result
     */
    async randomizeCommands(options: CommandRandomizeCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param options A `Command.randomizeCommands` request.
     *
     * @returns The Command.randomizeCommands helper result
     */
    async randomizeCommands(optionsOrCommands?: CommandRandomizeCommandsOptions | StoryboardCommand[], max?: number | null, min?: number | null, seed?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandRandomizeCommandsOptions = isCommandRandomizeCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, max: max, min: min, seed: seed } as CommandRandomizeCommandsOptions);
        return (await this.api.randomizeCommands(options)).value;
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     *
     * @returns The Command.removeCommands helper result
     */
    async removeCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     *
     * @returns The Command.removeCommands helper result
     */
    async removeCommands(commands: StoryboardCommand[], end: number | null): Promise<StoryboardCommand[]>;
    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind The `kind` value.
     *
     * @returns The Command.removeCommands helper result
     */
    async removeCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): Promise<StoryboardCommand[]>;
    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind The `kind` value.
     * @param start The range start.
     *
     * @returns The Command.removeCommands helper result
     */
    async removeCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): Promise<StoryboardCommand[]>;
    /**
     * Remove commands matching the kind or time range.
     *
     * @param options A `Command.removeCommands` request.
     *
     * @returns The Command.removeCommands helper result
     */
    async removeCommands(options: CommandRemoveCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Remove commands matching the kind or time range.
     *
     * @param options A `Command.removeCommands` request.
     *
     * @returns The Command.removeCommands helper result
     */
    async removeCommands(optionsOrCommands?: CommandRemoveCommandsOptions | StoryboardCommand[], end?: number | null, kind?: StoryboardCommandKind | null, start?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandRemoveCommandsOptions = isCommandRemoveCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, end: end, kind: kind, start: start } as CommandRemoveCommandsOptions);
        return (await this.api.removeCommands(options)).value;
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param start The range start.
     *
     * @returns The Command.reverseCommands helper result
     */
    async reverseCommands(commands: StoryboardCommand[], end: number, start: number): Promise<StoryboardCommand[]>;
    /**
     * Reverse command order and values in time about a span.
     *
     * @param options A `Command.reverseCommands` request.
     *
     * @returns The Command.reverseCommands helper result
     */
    async reverseCommands(options: CommandReverseCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Reverse command order and values in time about a span.
     *
     * @param options A `Command.reverseCommands` request.
     *
     * @returns The Command.reverseCommands helper result
     */
    async reverseCommands(optionsOrCommands?: CommandReverseCommandsOptions | StoryboardCommand[], end?: number, start?: number): Promise<StoryboardCommand[]> {
        const options: CommandReverseCommandsOptions = isCommandReverseCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, end: end, start: start } as CommandReverseCommandsOptions);
        return (await this.api.reverseCommands(options)).value;
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param factor The scaling factor.
     *
     * @returns The Command.scaleCommands helper result
     */
    async scaleCommands(commands: StoryboardCommand[], factor: number): Promise<StoryboardCommand[]>;
    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param factor The scaling factor.
     * @param anchor The scaling anchor time.
     *
     * @returns The Command.scaleCommands helper result
     */
    async scaleCommands(commands: StoryboardCommand[], factor: number, anchor: number | null): Promise<StoryboardCommand[]>;
    /**
     * Scale command times about an anchor by a factor.
     *
     * @param options A `Command.scaleCommands` request.
     *
     * @returns The Command.scaleCommands helper result
     */
    async scaleCommands(options: CommandScaleCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Scale command times about an anchor by a factor.
     *
     * @param options A `Command.scaleCommands` request.
     *
     * @returns The Command.scaleCommands helper result
     */
    async scaleCommands(optionsOrCommands?: CommandScaleCommandsOptions | StoryboardCommand[], factor?: number, anchor?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandScaleCommandsOptions = isCommandScaleCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, factor: factor, anchor: anchor } as CommandScaleCommandsOptions);
        return (await this.api.scaleCommands(options)).value;
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     *
     * @returns The Command.selectCommands helper result
     */
    async selectCommands(commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param end The range end.
     *
     * @returns The Command.selectCommands helper result
     */
    async selectCommands(commands: StoryboardCommand[], end: number | null): Promise<StoryboardCommand[]>;
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind The `kind` value.
     *
     * @returns The Command.selectCommands helper result
     */
    async selectCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): Promise<StoryboardCommand[]>;
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind The `kind` value.
     * @param start The range start.
     *
     * @returns The Command.selectCommands helper result
     */
    async selectCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): Promise<StoryboardCommand[]>;
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param options A `Command.selectCommands` request.
     *
     * @returns The Command.selectCommands helper result
     */
    async selectCommands(options: CommandSelectCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param options A `Command.selectCommands` request.
     *
     * @returns The Command.selectCommands helper result
     */
    async selectCommands(optionsOrCommands?: CommandSelectCommandsOptions | StoryboardCommand[], end?: number | null, kind?: StoryboardCommandKind | null, start?: number | null): Promise<StoryboardCommand[]> {
        const options: CommandSelectCommandsOptions = isCommandSelectCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, end: end, kind: kind, start: start } as CommandSelectCommandsOptions);
        return (await this.api.selectCommands(options)).value;
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     *
     * @returns The Command.setEasing helper result
     */
    async setEasing(commands: StoryboardCommand[], easing: Easing): Promise<StoryboardCommand[]>;
    /**
     * Set the easing function on every command in the set.
     *
     * @param options A `Command.setEasing` request.
     *
     * @returns The Command.setEasing helper result
     */
    async setEasing(options: CommandSetEasingOptions): Promise<StoryboardCommand[]>;
    /**
     * Set the easing function on every command in the set.
     *
     * @param options A `Command.setEasing` request.
     *
     * @returns The Command.setEasing helper result
     */
    async setEasing(optionsOrCommands?: CommandSetEasingOptions | StoryboardCommand[], easing?: Easing): Promise<StoryboardCommand[]> {
        const options: CommandSetEasingOptions = isCommandSetEasingOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, easing: easing } as CommandSetEasingOptions);
        return (await this.api.setEasing(options)).value;
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param delta The shift delta.
     *
     * @returns The Command.shiftCommands helper result
     */
    async shiftCommands(commands: StoryboardCommand[], delta: number): Promise<StoryboardCommand[]>;
    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param options A `Command.shiftCommands` request.
     *
     * @returns The Command.shiftCommands helper result
     */
    async shiftCommands(options: CommandShiftCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param options A `Command.shiftCommands` request.
     *
     * @returns The Command.shiftCommands helper result
     */
    async shiftCommands(optionsOrCommands?: CommandShiftCommandsOptions | StoryboardCommand[], delta?: number): Promise<StoryboardCommand[]> {
        const options: CommandShiftCommandsOptions = isCommandShiftCommandsOptions(optionsOrCommands)
            ? optionsOrCommands
            : ({ commands: optionsOrCommands, delta: delta } as CommandShiftCommandsOptions);
        return (await this.api.shiftCommands(options)).value;
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param at The split time.
     * @param commands The input commands.
     *
     * @returns The Command.splitCommands helper result
     */
    async splitCommands(at: number, commands: StoryboardCommand[]): Promise<StoryboardCommand[]>;
    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param options A `Command.splitCommands` request.
     *
     * @returns The Command.splitCommands helper result
     */
    async splitCommands(options: CommandSplitCommandsOptions): Promise<StoryboardCommand[]>;
    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param options A `Command.splitCommands` request.
     *
     * @returns The Command.splitCommands helper result
     */
    async splitCommands(optionsOrAt?: CommandSplitCommandsOptions | number, commands?: StoryboardCommand[]): Promise<StoryboardCommand[]> {
        const options: CommandSplitCommandsOptions = isCommandSplitCommandsOptions(optionsOrAt)
            ? optionsOrAt
            : ({ at: optionsOrAt, commands: commands } as CommandSplitCommandsOptions);
        return (await this.api.splitCommands(options)).value;
    }
}
