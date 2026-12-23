import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { CommandAPI } from '../../../../api/storyboarding/CommandAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { CommandValue } from '../../../../models/command/CommandValue';
import type { ParameterType } from '../../../../models/command/ParameterType';
import type { StoryboardCommand } from '../../../../models/command/StoryboardCommand';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CommandAlignCommandsOptions, CommandApplyBezierOptions, CommandApplyEasingOptions, CommandColorCreateOptions, CommandCreateOptions, CommandDuplicateCommandsOptions, CommandFilterCommandsOptions, CommandFlattenCommandsOptions, CommandMapCommandsOptions, CommandMergeCommandsOptions, CommandParameterCreateOptions, CommandQuantizeCommandsOptions, CommandRandomizeCommandsOptions, CommandRemoveCommandsOptions, CommandReverseCommandsOptions, CommandScalarCreateOptions, CommandScaleCommandsOptions, CommandSelectCommandsOptions, CommandSetEasingOptions, CommandShiftCommandsOptions, CommandSplitCommandsOptions, CommandVectorCreateOptions, HelperOptions } from '../../../options';
import { isCommandAlignCommandsOptions, isCommandApplyBezierOptions, isCommandApplyEasingOptions, isCommandColorCreateOptions, isCommandCreateOptions, isCommandDuplicateCommandsOptions, isCommandFilterCommandsOptions, isCommandFlattenCommandsOptions, isCommandMapCommandsOptions, isCommandMergeCommandsOptions, isCommandParameterCreateOptions, isCommandQuantizeCommandsOptions, isCommandRandomizeCommandsOptions, isCommandRemoveCommandsOptions, isCommandReverseCommandsOptions, isCommandScalarCreateOptions, isCommandScaleCommandsOptions, isCommandSelectCommandsOptions, isCommandSetEasingOptions, isCommandShiftCommandsOptions, isCommandSplitCommandsOptions, isCommandVectorCreateOptions, isHelperOptions } from '../../../options';
import type { CommandEasing } from '../../../options';
import { normalizeCommandEasing } from '../../../options';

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
    static alignCommands(commands: StoryboardCommand[]): StoryboardCommand[];
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param options The remaining options (`beat`, `offset`, `subdivision`, `valueStep`).
     *
     * @returns The command list aligned to the beat grid and value step
     */
    static alignCommands(commands: StoryboardCommand[], options?: Omit<CommandAlignCommandsOptions, 'commands'>): StoryboardCommand[];
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param options Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @returns The command list aligned to the beat grid and value step
     */
    static alignCommands(options: CommandAlignCommandsOptions): StoryboardCommand[];
    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param options Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @returns The command list aligned to the beat grid and value step
     */
    static alignCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandAlignCommandsOptions =
            args.length === 1 && isCommandAlignCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ commands: args[0] } as CommandAlignCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), commands: args[0] } as CommandAlignCommandsOptions)
            : (() => {
                  throw new TypeError(`alignCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).alignCommands(options)).value;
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
     * @returns The command list re-eased with the cubic-bezier curve
     */
    static applyBezier(commands: StoryboardCommand[], kind: StoryboardCommandKind, x1: number, y1: number, x2: number, y2: number): StoryboardCommand[];
    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param kind The command kind.
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param options The remaining options (`samples`).
     *
     * @returns The command list re-eased with the cubic-bezier curve
     */
    static applyBezier(commands: StoryboardCommand[], kind: StoryboardCommandKind, x1: number, y1: number, x2: number, y2: number, options?: Omit<CommandApplyBezierOptions, 'commands' | 'kind' | 'x1' | 'y1' | 'x2' | 'y2'>): StoryboardCommand[];
    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param options Re-ease command spans using a cubic-bezier control curve.
     *
     * @returns The command list re-eased with the cubic-bezier curve
     */
    static applyBezier(options: CommandApplyBezierOptions): StoryboardCommand[];
    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param options Re-ease command spans using a cubic-bezier control curve.
     *
     * @returns The command list re-eased with the cubic-bezier curve
     */
    static applyBezier(...args: unknown[]): StoryboardCommand[] {
        const options: CommandApplyBezierOptions =
            args.length === 1 && isCommandApplyBezierOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ commands: args[0], kind: args[1], x1: args[2], y1: args[3], x2: args[4], y2: args[5] } as CommandApplyBezierOptions)
            : args.length === 7
            ? ({ ...(args[6] as object | undefined), commands: args[0], kind: args[1], x1: args[2], y1: args[3], x2: args[4], y2: args[5] } as CommandApplyBezierOptions)
            : (() => {
                  throw new TypeError(`applyBezier: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).applyBezier(options)).value;
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param kind The command kind.
     * @param easing The easing function.
     *
     * @returns The command list re-eased across the requested spans
     */
    static applyEasing(commands: StoryboardCommand[], kind: StoryboardCommandKind, easing: CommandEasing): StoryboardCommand[];
    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param kind The command kind.
     * @param easing The easing function.
     * @param options The remaining options (`samples`).
     *
     * @returns The command list re-eased across the requested spans
     */
    static applyEasing(commands: StoryboardCommand[], kind: StoryboardCommandKind, easing: CommandEasing, options?: Omit<CommandApplyEasingOptions, 'commands' | 'kind' | 'easing'>): StoryboardCommand[];
    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param options Re-ease command spans using the requested easing function.
     *
     * @returns The command list re-eased across the requested spans
     */
    static applyEasing(options: CommandApplyEasingOptions): StoryboardCommand[];
    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param options Re-ease command spans using the requested easing function.
     *
     * @returns The command list re-eased across the requested spans
     */
    static applyEasing(...args: unknown[]): StoryboardCommand[] {
        const options: CommandApplyEasingOptions =
            args.length === 1 && isCommandApplyEasingOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ commands: args[0], kind: args[1], easing: args[2] } as CommandApplyEasingOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), commands: args[0], kind: args[1], easing: args[2] } as CommandApplyEasingOptions)
            : (() => {
                  throw new TypeError(`applyEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).applyEasing(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['applyEasing']>[0])).value;
    }

    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The transformed command list
     */
    static call(name: string): StoryboardCommand[];
    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The transformed command list
     */
    static call(name: string, input: unknown): StoryboardCommand[];
    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    static call(options: HelperOptions): StoryboardCommand[];
    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    static call(...args: unknown[]): StoryboardCommand[] {
        const options: HelperOptions =
            args.length === 1 && isHelperOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as HelperOptions)
            : args.length === 2
            ? ({ name: args[0], input: args[1] } as HelperOptions)
            : (() => {
                  throw new TypeError(`call: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).call(options)).value;
    }

    /**
     * Build an `anchor` command from start and end anchor offsets.
     *
     * @param time The command start time in milliseconds.
     * @param anchor The start field of CommandVectorCreateRequest.
     *
     * @returns The new `anchor` command
     */
    static createAnchor(time: number, anchor: Vector2): StoryboardCommand;
    /**
     * Build an `anchor` command from start and end anchor offsets.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startAnchor The start field of CommandVectorCreateRequest.
     * @param endAnchor The end field of CommandVectorCreateRequest.
     *
     * @returns The new `anchor` command
     */
    static createAnchor(startTime: number, endTime: number | null, startAnchor: Vector2, endAnchor: Vector2 | null): StoryboardCommand;
    /**
     * Build an `anchor` command from start and end anchor offsets.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startAnchor The start field of CommandVectorCreateRequest.
     * @param endAnchor The end field of CommandVectorCreateRequest.
     *
     * @returns The new `anchor` command
     */
    static createAnchor(easing: CommandEasing, startTime: number, endTime: number | null, startAnchor: Vector2, endAnchor: Vector2 | null): StoryboardCommand;
    /**
     * Build an `anchor` command from start and end anchor offsets.
     *
     * @param options A request to build a vector command (move, scaleVec, anchor).
     *
     * @returns The new `anchor` command
     */
    static createAnchor(options: CommandVectorCreateOptions): StoryboardCommand;
    /**
     * Build an `anchor` command from start and end anchor offsets.
     *
     * @param options A request to build a vector command (move, scaleVec, anchor).
     *
     * @returns The new `anchor` command
     */
    static createAnchor(...args: unknown[]): StoryboardCommand {
        const options: CommandVectorCreateOptions =
            args.length === 1 && isCommandVectorCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as CommandVectorCreateOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as CommandVectorCreateOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandVectorCreateOptions)
            : (() => {
                  throw new TypeError(`createAnchor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createAnchor(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createAnchor']>[0]));
    }

    /**
     * Build a `color` command from start and end RGB colors.
     *
     * @param time The command start time in milliseconds.
     * @param color The start field of CommandColorCreateRequest.
     *
     * @returns The new `color` command
     */
    static createColor(time: number, color: Color4): StoryboardCommand;
    /**
     * Build a `color` command from start and end RGB colors.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @returns The new `color` command
     */
    static createColor(startTime: number, endTime: number | null, startColor: Color4, endColor: Color4 | null): StoryboardCommand;
    /**
     * Build a `color` command from start and end RGB colors.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @returns The new `color` command
     */
    static createColor(easing: CommandEasing, startTime: number, endTime: number | null, startColor: Color4, endColor: Color4 | null): StoryboardCommand;
    /**
     * Build a `color` command from start and end RGB colors.
     *
     * @param options A request to build a color command (color, colorHsb).
     *
     * @returns The new `color` command
     */
    static createColor(options: CommandColorCreateOptions): StoryboardCommand;
    /**
     * Build a `color` command from start and end RGB colors.
     *
     * @param options A request to build a color command (color, colorHsb).
     *
     * @returns The new `color` command
     */
    static createColor(...args: unknown[]): StoryboardCommand {
        const options: CommandColorCreateOptions =
            args.length === 1 && isCommandColorCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as CommandColorCreateOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as CommandColorCreateOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandColorCreateOptions)
            : (() => {
                  throw new TypeError(`createColor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createColor(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createColor']>[0]));
    }

    /**
     * Build a `colorHsb` command from start and end HSB colors.
     *
     * @param time The command start time in milliseconds.
     * @param color The start field of CommandColorCreateRequest.
     *
     * @returns The new `colorHsb` command
     */
    static createColorHsb(time: number, color: Color4): StoryboardCommand;
    /**
     * Build a `colorHsb` command from start and end HSB colors.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @returns The new `colorHsb` command
     */
    static createColorHsb(startTime: number, endTime: number | null, startColor: Color4, endColor: Color4 | null): StoryboardCommand;
    /**
     * Build a `colorHsb` command from start and end HSB colors.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @returns The new `colorHsb` command
     */
    static createColorHsb(easing: CommandEasing, startTime: number, endTime: number | null, startColor: Color4, endColor: Color4 | null): StoryboardCommand;
    /**
     * Build a `colorHsb` command from start and end HSB colors.
     *
     * @param options A request to build a color command (color, colorHsb).
     *
     * @returns The new `colorHsb` command
     */
    static createColorHsb(options: CommandColorCreateOptions): StoryboardCommand;
    /**
     * Build a `colorHsb` command from start and end HSB colors.
     *
     * @param options A request to build a color command (color, colorHsb).
     *
     * @returns The new `colorHsb` command
     */
    static createColorHsb(...args: unknown[]): StoryboardCommand {
        const options: CommandColorCreateOptions =
            args.length === 1 && isCommandColorCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as CommandColorCreateOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as CommandColorCreateOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandColorCreateOptions)
            : (() => {
                  throw new TypeError(`createColorHsb: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createColorHsb(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createColorHsb']>[0]));
    }

    /**
     * Build a storyboard command of any kind from typed start and end values.
     *
     * @param kind The command kind.
     * @param time The command start time in milliseconds.
     * @param value The value at the start time.
     *
     * @returns The new command
     */
    static createCommand(kind: StoryboardCommandKind, time: number, value: CommandValue): StoryboardCommand;
    /**
     * Build a storyboard command of any kind from typed start and end values.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startValue The value at the start time.
     * @param endValue The value at the end time; defaults to `start`.
     *
     * @returns The new command
     */
    static createCommand(kind: StoryboardCommandKind, startTime: number, endTime: number | null, startValue: CommandValue, endValue: CommandValue | null): StoryboardCommand;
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
     * @returns The new command
     */
    static createCommand(kind: StoryboardCommandKind, easing: CommandEasing, startTime: number, endTime: number | null, startValue: CommandValue, endValue: CommandValue | null): StoryboardCommand;
    /**
     * Build a storyboard command of any kind from typed start and end values.
     *
     * @param options A request to build a command of any kind from typed endpoint values.
     *
     * @returns The new command
     */
    static createCommand(options: CommandCreateOptions): StoryboardCommand;
    /**
     * Build a storyboard command of any kind from typed start and end values.
     *
     * @param options A request to build a command of any kind from typed endpoint values.
     *
     * @returns The new command
     */
    static createCommand(...args: unknown[]): StoryboardCommand {
        const options: CommandCreateOptions =
            args.length === 1 && isCommandCreateOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ kind: args[0], startTime: args[1], endTime: args[1], start: args[2], end: args[2] } as CommandCreateOptions)
            : args.length === 5
            ? ({ kind: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandCreateOptions)
            : args.length === 6
            ? ({ kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as CommandCreateOptions)
            : (() => {
                  throw new TypeError(`createCommand: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createCommand(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createCommand']>[0]));
    }

    /**
     * Build a `fade` command from start and end opacities.
     *
     * @param time The command start time in milliseconds.
     * @param fade The start field of CommandScalarCreateRequest.
     *
     * @returns The new `fade` command
     */
    static createFade(time: number, fade: number): StoryboardCommand;
    /**
     * Build a `fade` command from start and end opacities.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startFade The start field of CommandScalarCreateRequest.
     * @param endFade The end field of CommandScalarCreateRequest.
     *
     * @returns The new `fade` command
     */
    static createFade(startTime: number, endTime: number | null, startFade: number, endFade: number | null): StoryboardCommand;
    /**
     * Build a `fade` command from start and end opacities.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startFade The start field of CommandScalarCreateRequest.
     * @param endFade The end field of CommandScalarCreateRequest.
     *
     * @returns The new `fade` command
     */
    static createFade(easing: CommandEasing, startTime: number, endTime: number | null, startFade: number, endFade: number | null): StoryboardCommand;
    /**
     * Build a `fade` command from start and end opacities.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @returns The new `fade` command
     */
    static createFade(options: CommandScalarCreateOptions): StoryboardCommand;
    /**
     * Build a `fade` command from start and end opacities.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @returns The new `fade` command
     */
    static createFade(...args: unknown[]): StoryboardCommand {
        const options: CommandScalarCreateOptions =
            args.length === 1 && isCommandScalarCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as CommandScalarCreateOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as CommandScalarCreateOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandScalarCreateOptions)
            : (() => {
                  throw new TypeError(`createFade: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createFade(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createFade']>[0]));
    }

    /**
     * Build a `move` command from start and end positions.
     *
     * @param time The command start time in milliseconds.
     * @param position The start field of CommandVectorCreateRequest.
     *
     * @returns The new `move` command
     */
    static createMove(time: number, position: Vector2): StoryboardCommand;
    /**
     * Build a `move` command from start and end positions.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startPosition The start field of CommandVectorCreateRequest.
     * @param endPosition The end field of CommandVectorCreateRequest.
     *
     * @returns The new `move` command
     */
    static createMove(startTime: number, endTime: number | null, startPosition: Vector2, endPosition: Vector2 | null): StoryboardCommand;
    /**
     * Build a `move` command from start and end positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startPosition The start field of CommandVectorCreateRequest.
     * @param endPosition The end field of CommandVectorCreateRequest.
     *
     * @returns The new `move` command
     */
    static createMove(easing: CommandEasing, startTime: number, endTime: number | null, startPosition: Vector2, endPosition: Vector2 | null): StoryboardCommand;
    /**
     * Build a `move` command from start and end positions.
     *
     * @param options A request to build a vector command (move, scaleVec, anchor).
     *
     * @returns The new `move` command
     */
    static createMove(options: CommandVectorCreateOptions): StoryboardCommand;
    /**
     * Build a `move` command from start and end positions.
     *
     * @param options A request to build a vector command (move, scaleVec, anchor).
     *
     * @returns The new `move` command
     */
    static createMove(...args: unknown[]): StoryboardCommand {
        const options: CommandVectorCreateOptions =
            args.length === 1 && isCommandVectorCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as CommandVectorCreateOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as CommandVectorCreateOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandVectorCreateOptions)
            : (() => {
                  throw new TypeError(`createMove: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createMove(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createMove']>[0]));
    }

    /**
     * Build a `moveX` command from start and end X positions.
     *
     * @param time The command start time in milliseconds.
     * @param x The start field of CommandScalarCreateRequest.
     *
     * @returns The new `moveX` command
     */
    static createMoveX(time: number, x: number): StoryboardCommand;
    /**
     * Build a `moveX` command from start and end X positions.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startX The start field of CommandScalarCreateRequest.
     * @param endX The end field of CommandScalarCreateRequest.
     *
     * @returns The new `moveX` command
     */
    static createMoveX(startTime: number, endTime: number | null, startX: number, endX: number | null): StoryboardCommand;
    /**
     * Build a `moveX` command from start and end X positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startX The start field of CommandScalarCreateRequest.
     * @param endX The end field of CommandScalarCreateRequest.
     *
     * @returns The new `moveX` command
     */
    static createMoveX(easing: CommandEasing, startTime: number, endTime: number | null, startX: number, endX: number | null): StoryboardCommand;
    /**
     * Build a `moveX` command from start and end X positions.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @returns The new `moveX` command
     */
    static createMoveX(options: CommandScalarCreateOptions): StoryboardCommand;
    /**
     * Build a `moveX` command from start and end X positions.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @returns The new `moveX` command
     */
    static createMoveX(...args: unknown[]): StoryboardCommand {
        const options: CommandScalarCreateOptions =
            args.length === 1 && isCommandScalarCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as CommandScalarCreateOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as CommandScalarCreateOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandScalarCreateOptions)
            : (() => {
                  throw new TypeError(`createMoveX: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createMoveX(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createMoveX']>[0]));
    }

    /**
     * Build a `moveY` command from start and end Y positions.
     *
     * @param time The command start time in milliseconds.
     * @param y The start field of CommandScalarCreateRequest.
     *
     * @returns The new `moveY` command
     */
    static createMoveY(time: number, y: number): StoryboardCommand;
    /**
     * Build a `moveY` command from start and end Y positions.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startY The start field of CommandScalarCreateRequest.
     * @param endY The end field of CommandScalarCreateRequest.
     *
     * @returns The new `moveY` command
     */
    static createMoveY(startTime: number, endTime: number | null, startY: number, endY: number | null): StoryboardCommand;
    /**
     * Build a `moveY` command from start and end Y positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startY The start field of CommandScalarCreateRequest.
     * @param endY The end field of CommandScalarCreateRequest.
     *
     * @returns The new `moveY` command
     */
    static createMoveY(easing: CommandEasing, startTime: number, endTime: number | null, startY: number, endY: number | null): StoryboardCommand;
    /**
     * Build a `moveY` command from start and end Y positions.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @returns The new `moveY` command
     */
    static createMoveY(options: CommandScalarCreateOptions): StoryboardCommand;
    /**
     * Build a `moveY` command from start and end Y positions.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @returns The new `moveY` command
     */
    static createMoveY(...args: unknown[]): StoryboardCommand {
        const options: CommandScalarCreateOptions =
            args.length === 1 && isCommandScalarCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as CommandScalarCreateOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as CommandScalarCreateOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandScalarCreateOptions)
            : (() => {
                  throw new TypeError(`createMoveY: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createMoveY(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createMoveY']>[0]));
    }

    /**
     * Build a `parameter` command (additive, flipH or flipV) over a time range.
     *
     * @param time The command start time in milliseconds.
     * @param parameter The parameter to apply.
     *
     * @returns The new parameter command
     */
    static createParameter(time: number, parameter: ParameterType): StoryboardCommand;
    /**
     * Build a `parameter` command (additive, flipH or flipV) over a time range.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param parameter The parameter to apply.
     *
     * @returns The new parameter command
     */
    static createParameter(startTime: number, endTime: number | null, parameter: ParameterType): StoryboardCommand;
    /**
     * Build a `parameter` command (additive, flipH or flipV) over a time range.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param parameter The parameter to apply.
     *
     * @returns The new parameter command
     */
    static createParameter(easing: CommandEasing, startTime: number, endTime: number | null, parameter: ParameterType): StoryboardCommand;
    /**
     * Build a `parameter` command (additive, flipH or flipV) over a time range.
     *
     * @param options A request to build a parameter command (additive, flipH, flipV).
     *
     * @returns The new parameter command
     */
    static createParameter(options: CommandParameterCreateOptions): StoryboardCommand;
    /**
     * Build a `parameter` command (additive, flipH or flipV) over a time range.
     *
     * @param options A request to build a parameter command (additive, flipH, flipV).
     *
     * @returns The new parameter command
     */
    static createParameter(...args: unknown[]): StoryboardCommand {
        const options: CommandParameterCreateOptions =
            args.length === 1 && isCommandParameterCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], parameter: args[1] } as CommandParameterCreateOptions)
            : args.length === 3
            ? ({ startTime: args[0], endTime: args[1], parameter: args[2] } as CommandParameterCreateOptions)
            : args.length === 4
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], parameter: args[3] } as CommandParameterCreateOptions)
            : (() => {
                  throw new TypeError(`createParameter: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createParameter(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createParameter']>[0]));
    }

    /**
     * Build a `rotate` command from start and end rotations in radians.
     *
     * @param time The command start time in milliseconds.
     * @param rotation The start field of CommandScalarCreateRequest.
     *
     * @returns The new `rotate` command
     */
    static createRotate(time: number, rotation: number): StoryboardCommand;
    /**
     * Build a `rotate` command from start and end rotations in radians.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startRotation The start field of CommandScalarCreateRequest.
     * @param endRotation The end field of CommandScalarCreateRequest.
     *
     * @returns The new `rotate` command
     */
    static createRotate(startTime: number, endTime: number | null, startRotation: number, endRotation: number | null): StoryboardCommand;
    /**
     * Build a `rotate` command from start and end rotations in radians.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startRotation The start field of CommandScalarCreateRequest.
     * @param endRotation The end field of CommandScalarCreateRequest.
     *
     * @returns The new `rotate` command
     */
    static createRotate(easing: CommandEasing, startTime: number, endTime: number | null, startRotation: number, endRotation: number | null): StoryboardCommand;
    /**
     * Build a `rotate` command from start and end rotations in radians.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @returns The new `rotate` command
     */
    static createRotate(options: CommandScalarCreateOptions): StoryboardCommand;
    /**
     * Build a `rotate` command from start and end rotations in radians.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @returns The new `rotate` command
     */
    static createRotate(...args: unknown[]): StoryboardCommand {
        const options: CommandScalarCreateOptions =
            args.length === 1 && isCommandScalarCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as CommandScalarCreateOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as CommandScalarCreateOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandScalarCreateOptions)
            : (() => {
                  throw new TypeError(`createRotate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createRotate(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createRotate']>[0]));
    }

    /**
     * Build a uniform `scale` command from start and end scales.
     *
     * @param time The command start time in milliseconds.
     * @param scale The start field of CommandScalarCreateRequest.
     *
     * @returns The new `scale` command
     */
    static createScale(time: number, scale: number): StoryboardCommand;
    /**
     * Build a uniform `scale` command from start and end scales.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandScalarCreateRequest.
     * @param endScale The end field of CommandScalarCreateRequest.
     *
     * @returns The new `scale` command
     */
    static createScale(startTime: number, endTime: number | null, startScale: number, endScale: number | null): StoryboardCommand;
    /**
     * Build a uniform `scale` command from start and end scales.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandScalarCreateRequest.
     * @param endScale The end field of CommandScalarCreateRequest.
     *
     * @returns The new `scale` command
     */
    static createScale(easing: CommandEasing, startTime: number, endTime: number | null, startScale: number, endScale: number | null): StoryboardCommand;
    /**
     * Build a uniform `scale` command from start and end scales.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @returns The new `scale` command
     */
    static createScale(options: CommandScalarCreateOptions): StoryboardCommand;
    /**
     * Build a uniform `scale` command from start and end scales.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @returns The new `scale` command
     */
    static createScale(...args: unknown[]): StoryboardCommand {
        const options: CommandScalarCreateOptions =
            args.length === 1 && isCommandScalarCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as CommandScalarCreateOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as CommandScalarCreateOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandScalarCreateOptions)
            : (() => {
                  throw new TypeError(`createScale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createScale(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createScale']>[0]));
    }

    /**
     * Build a `scaleVec` command from start and end per-axis scales.
     *
     * @param time The command start time in milliseconds.
     * @param scale The start field of CommandVectorCreateRequest.
     *
     * @returns The new `scaleVec` command
     */
    static createScaleVec(time: number, scale: Vector2): StoryboardCommand;
    /**
     * Build a `scaleVec` command from start and end per-axis scales.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandVectorCreateRequest.
     * @param endScale The end field of CommandVectorCreateRequest.
     *
     * @returns The new `scaleVec` command
     */
    static createScaleVec(startTime: number, endTime: number | null, startScale: Vector2, endScale: Vector2 | null): StoryboardCommand;
    /**
     * Build a `scaleVec` command from start and end per-axis scales.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandVectorCreateRequest.
     * @param endScale The end field of CommandVectorCreateRequest.
     *
     * @returns The new `scaleVec` command
     */
    static createScaleVec(easing: CommandEasing, startTime: number, endTime: number | null, startScale: Vector2, endScale: Vector2 | null): StoryboardCommand;
    /**
     * Build a `scaleVec` command from start and end per-axis scales.
     *
     * @param options A request to build a vector command (move, scaleVec, anchor).
     *
     * @returns The new `scaleVec` command
     */
    static createScaleVec(options: CommandVectorCreateOptions): StoryboardCommand;
    /**
     * Build a `scaleVec` command from start and end per-axis scales.
     *
     * @param options A request to build a vector command (move, scaleVec, anchor).
     *
     * @returns The new `scaleVec` command
     */
    static createScaleVec(...args: unknown[]): StoryboardCommand {
        const options: CommandVectorCreateOptions =
            args.length === 1 && isCommandVectorCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as CommandVectorCreateOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as CommandVectorCreateOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandVectorCreateOptions)
            : (() => {
                  throw new TypeError(`createScaleVec: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).createScaleVec(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['createScaleVec']>[0]));
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     *
     * @returns The command list with duplicated copies appended
     */
    static duplicateCommands(commands: StoryboardCommand[]): StoryboardCommand[];
    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param options The remaining options (`count`, `offset`).
     *
     * @returns The command list with duplicated copies appended
     */
    static duplicateCommands(commands: StoryboardCommand[], options?: Omit<CommandDuplicateCommandsOptions, 'commands'>): StoryboardCommand[];
    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param options Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @returns The command list with duplicated copies appended
     */
    static duplicateCommands(options: CommandDuplicateCommandsOptions): StoryboardCommand[];
    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param options Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @returns The command list with duplicated copies appended
     */
    static duplicateCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandDuplicateCommandsOptions =
            args.length === 1 && isCommandDuplicateCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ commands: args[0] } as CommandDuplicateCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), commands: args[0] } as CommandDuplicateCommandsOptions)
            : (() => {
                  throw new TypeError(`duplicateCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).duplicateCommands(options)).value;
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     *
     * @returns The command list after filtering matches
     */
    static filterCommands(commands: StoryboardCommand[]): StoryboardCommand[];
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param options The remaining options (`end`, `kind`, `start`).
     *
     * @returns The command list after filtering matches
     */
    static filterCommands(commands: StoryboardCommand[], options?: Omit<CommandFilterCommandsOptions, 'commands'>): StoryboardCommand[];
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param options Keep only commands matching the kind or time range.
     *
     * @returns The command list after filtering matches
     */
    static filterCommands(options: CommandFilterCommandsOptions): StoryboardCommand[];
    /**
     * Keep only commands matching the kind or time range.
     *
     * @param options Keep only commands matching the kind or time range.
     *
     * @returns The command list after filtering matches
     */
    static filterCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandFilterCommandsOptions =
            args.length === 1 && isCommandFilterCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ commands: args[0] } as CommandFilterCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), commands: args[0] } as CommandFilterCommandsOptions)
            : (() => {
                  throw new TypeError(`filterCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).filterCommands(options)).value;
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     *
     * @returns The commands flattened to a constant value or mode
     */
    static flattenCommands(commands: StoryboardCommand[]): StoryboardCommand[];
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param options The remaining options (`kind`, `mode`, `value`).
     *
     * @returns The commands flattened to a constant value or mode
     */
    static flattenCommands(commands: StoryboardCommand[], options?: Omit<CommandFlattenCommandsOptions, 'commands'>): StoryboardCommand[];
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param options Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @returns The commands flattened to a constant value or mode
     */
    static flattenCommands(options: CommandFlattenCommandsOptions): StoryboardCommand[];
    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param options Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @returns The commands flattened to a constant value or mode
     */
    static flattenCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandFlattenCommandsOptions =
            args.length === 1 && isCommandFlattenCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ commands: args[0] } as CommandFlattenCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), commands: args[0] } as CommandFlattenCommandsOptions)
            : (() => {
                  throw new TypeError(`flattenCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).flattenCommands(options)).value;
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     *
     * @returns The command list with scalar values mapped
     */
    static mapCommands(commands: StoryboardCommand[]): StoryboardCommand[];
    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param options The remaining options (`valueOffset`, `valueScale`).
     *
     * @returns The command list with scalar values mapped
     */
    static mapCommands(commands: StoryboardCommand[], options?: Omit<CommandMapCommandsOptions, 'commands'>): StoryboardCommand[];
    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param options Map scalar command values through a scale and offset transform.
     *
     * @returns The command list with scalar values mapped
     */
    static mapCommands(options: CommandMapCommandsOptions): StoryboardCommand[];
    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param options Map scalar command values through a scale and offset transform.
     *
     * @returns The command list with scalar values mapped
     */
    static mapCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandMapCommandsOptions =
            args.length === 1 && isCommandMapCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ commands: args[0] } as CommandMapCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), commands: args[0] } as CommandMapCommandsOptions)
            : (() => {
                  throw new TypeError(`mapCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).mapCommands(options)).value;
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     *
     * @returns The command list with adjacent compatible commands merged
     */
    static mergeCommands(commands: StoryboardCommand[]): StoryboardCommand[];
    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param options The remaining options (`tolerance`).
     *
     * @returns The command list with adjacent compatible commands merged
     */
    static mergeCommands(commands: StoryboardCommand[], options?: Omit<CommandMergeCommandsOptions, 'commands'>): StoryboardCommand[];
    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param options Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @returns The command list with adjacent compatible commands merged
     */
    static mergeCommands(options: CommandMergeCommandsOptions): StoryboardCommand[];
    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param options Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @returns The command list with adjacent compatible commands merged
     */
    static mergeCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandMergeCommandsOptions =
            args.length === 1 && isCommandMergeCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ commands: args[0] } as CommandMergeCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), commands: args[0] } as CommandMergeCommandsOptions)
            : (() => {
                  throw new TypeError(`mergeCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).mergeCommands(options)).value;
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     *
     * @returns The command list quantized in time and value
     */
    static quantizeCommands(commands: StoryboardCommand[]): StoryboardCommand[];
    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param options The remaining options (`timeStep`, `valueStep`).
     *
     * @returns The command list quantized in time and value
     */
    static quantizeCommands(commands: StoryboardCommand[], options?: Omit<CommandQuantizeCommandsOptions, 'commands'>): StoryboardCommand[];
    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param options Round command times and scalar values to the requested steps.
     *
     * @returns The command list quantized in time and value
     */
    static quantizeCommands(options: CommandQuantizeCommandsOptions): StoryboardCommand[];
    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param options Round command times and scalar values to the requested steps.
     *
     * @returns The command list quantized in time and value
     */
    static quantizeCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandQuantizeCommandsOptions =
            args.length === 1 && isCommandQuantizeCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ commands: args[0] } as CommandQuantizeCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), commands: args[0] } as CommandQuantizeCommandsOptions)
            : (() => {
                  throw new TypeError(`quantizeCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).quantizeCommands(options)).value;
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     *
     * @returns The command list with seeded value jitter applied
     */
    static randomizeCommands(commands: StoryboardCommand[]): StoryboardCommand[];
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param options The remaining options (`max`, `min`, `seed`).
     *
     * @returns The command list with seeded value jitter applied
     */
    static randomizeCommands(commands: StoryboardCommand[], options?: Omit<CommandRandomizeCommandsOptions, 'commands'>): StoryboardCommand[];
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param options Add seeded jitter to command endpoint values within a range.
     *
     * @returns The command list with seeded value jitter applied
     */
    static randomizeCommands(options: CommandRandomizeCommandsOptions): StoryboardCommand[];
    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param options Add seeded jitter to command endpoint values within a range.
     *
     * @returns The command list with seeded value jitter applied
     */
    static randomizeCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandRandomizeCommandsOptions =
            args.length === 1 && isCommandRandomizeCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ commands: args[0] } as CommandRandomizeCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), commands: args[0] } as CommandRandomizeCommandsOptions)
            : (() => {
                  throw new TypeError(`randomizeCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).randomizeCommands(options)).value;
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     *
     * @returns The command list with matching commands removed
     */
    static removeCommands(commands: StoryboardCommand[]): StoryboardCommand[];
    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param options The remaining options (`end`, `kind`, `start`).
     *
     * @returns The command list with matching commands removed
     */
    static removeCommands(commands: StoryboardCommand[], options?: Omit<CommandRemoveCommandsOptions, 'commands'>): StoryboardCommand[];
    /**
     * Remove commands matching the kind or time range.
     *
     * @param options Remove commands matching the kind or time range.
     *
     * @returns The command list with matching commands removed
     */
    static removeCommands(options: CommandRemoveCommandsOptions): StoryboardCommand[];
    /**
     * Remove commands matching the kind or time range.
     *
     * @param options Remove commands matching the kind or time range.
     *
     * @returns The command list with matching commands removed
     */
    static removeCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandRemoveCommandsOptions =
            args.length === 1 && isCommandRemoveCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ commands: args[0] } as CommandRemoveCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), commands: args[0] } as CommandRemoveCommandsOptions)
            : (() => {
                  throw new TypeError(`removeCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).removeCommands(options)).value;
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param start The range start.
     * @param end The range end.
     *
     * @returns The reversed command list
     */
    static reverseCommands(commands: StoryboardCommand[], start: number, end: number): StoryboardCommand[];
    /**
     * Reverse command order and values in time about a span.
     *
     * @param options Reverse command order and values in time about a span.
     *
     * @returns The reversed command list
     */
    static reverseCommands(options: CommandReverseCommandsOptions): StoryboardCommand[];
    /**
     * Reverse command order and values in time about a span.
     *
     * @param options Reverse command order and values in time about a span.
     *
     * @returns The reversed command list
     */
    static reverseCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandReverseCommandsOptions =
            args.length === 1 && isCommandReverseCommandsOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ commands: args[0], start: args[1], end: args[2] } as CommandReverseCommandsOptions)
            : (() => {
                  throw new TypeError(`reverseCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).reverseCommands(options)).value;
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param factor The scaling factor.
     *
     * @returns The commands with times scaled around the anchor
     */
    static scaleCommands(commands: StoryboardCommand[], factor: number): StoryboardCommand[];
    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param factor The scaling factor.
     * @param options The remaining options (`anchor`).
     *
     * @returns The commands with times scaled around the anchor
     */
    static scaleCommands(commands: StoryboardCommand[], factor: number, options?: Omit<CommandScaleCommandsOptions, 'commands' | 'factor'>): StoryboardCommand[];
    /**
     * Scale command times about an anchor by a factor.
     *
     * @param options Scale command times about an anchor by a factor.
     *
     * @returns The commands with times scaled around the anchor
     */
    static scaleCommands(options: CommandScaleCommandsOptions): StoryboardCommand[];
    /**
     * Scale command times about an anchor by a factor.
     *
     * @param options Scale command times about an anchor by a factor.
     *
     * @returns The commands with times scaled around the anchor
     */
    static scaleCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandScaleCommandsOptions =
            args.length === 1 && isCommandScaleCommandsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ commands: args[0], factor: args[1] } as CommandScaleCommandsOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), commands: args[0], factor: args[1] } as CommandScaleCommandsOptions)
            : (() => {
                  throw new TypeError(`scaleCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).scaleCommands(options)).value;
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     *
     * @returns The commands matching the kind and time filter
     */
    static selectCommands(commands: StoryboardCommand[]): StoryboardCommand[];
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param options The remaining options (`end`, `kind`, `start`).
     *
     * @returns The commands matching the kind and time filter
     */
    static selectCommands(commands: StoryboardCommand[], options?: Omit<CommandSelectCommandsOptions, 'commands'>): StoryboardCommand[];
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param options Select commands matching a kind and/or time range without mutating the input.
     *
     * @returns The commands matching the kind and time filter
     */
    static selectCommands(options: CommandSelectCommandsOptions): StoryboardCommand[];
    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param options Select commands matching a kind and/or time range without mutating the input.
     *
     * @returns The commands matching the kind and time filter
     */
    static selectCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandSelectCommandsOptions =
            args.length === 1 && isCommandSelectCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ commands: args[0] } as CommandSelectCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), commands: args[0] } as CommandSelectCommandsOptions)
            : (() => {
                  throw new TypeError(`selectCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).selectCommands(options)).value;
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     *
     * @returns The command list with the easing updated
     */
    static setEasing(commands: StoryboardCommand[], easing: CommandEasing): StoryboardCommand[];
    /**
     * Set the easing function on every command in the set.
     *
     * @param options Set the easing function on every command in the set.
     *
     * @returns The command list with the easing updated
     */
    static setEasing(options: CommandSetEasingOptions): StoryboardCommand[];
    /**
     * Set the easing function on every command in the set.
     *
     * @param options Set the easing function on every command in the set.
     *
     * @returns The command list with the easing updated
     */
    static setEasing(...args: unknown[]): StoryboardCommand[] {
        const options: CommandSetEasingOptions =
            args.length === 1 && isCommandSetEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ commands: args[0], easing: args[1] } as CommandSetEasingOptions)
            : (() => {
                  throw new TypeError(`setEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).setEasing(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<CommandAPI['setEasing']>[0])).value;
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param delta The shift delta.
     *
     * @returns The commands with start and end times shifted
     */
    static shiftCommands(commands: StoryboardCommand[], delta: number): StoryboardCommand[];
    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param options Shift every command's start and end time by a delta in milliseconds.
     *
     * @returns The commands with start and end times shifted
     */
    static shiftCommands(options: CommandShiftCommandsOptions): StoryboardCommand[];
    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param options Shift every command's start and end time by a delta in milliseconds.
     *
     * @returns The commands with start and end times shifted
     */
    static shiftCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandShiftCommandsOptions =
            args.length === 1 && isCommandShiftCommandsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ commands: args[0], delta: args[1] } as CommandShiftCommandsOptions)
            : (() => {
                  throw new TypeError(`shiftCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).shiftCommands(options)).value;
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param commands The input commands.
     * @param at The split time.
     *
     * @returns The command list split at the requested time
     */
    static splitCommands(commands: StoryboardCommand[], at: number): StoryboardCommand[];
    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param options Split commands spanning a time into two linear pieces.
     *
     * @returns The command list split at the requested time
     */
    static splitCommands(options: CommandSplitCommandsOptions): StoryboardCommand[];
    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param options Split commands spanning a time into two linear pieces.
     *
     * @returns The command list split at the requested time
     */
    static splitCommands(...args: unknown[]): StoryboardCommand[] {
        const options: CommandSplitCommandsOptions =
            args.length === 1 && isCommandSplitCommandsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ commands: args[0], at: args[1] } as CommandSplitCommandsOptions)
            : (() => {
                  throw new TypeError(`splitCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new CommandAPI(this.configuration).splitCommands(options)).value;
    }
}
