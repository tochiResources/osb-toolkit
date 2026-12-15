import { CommandAPI } from '../../api/CommandAPI';
import type { CommandHelperOptions, HelperOptions } from '../options';
import { isHelperOptions } from '../options';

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
     * @returns The Command.alignCommands helper result
     */
    async alignCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.alignCommands(options)).value;
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @returns The Command.applyBezier helper result
     */
    async applyBezier(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.applyBezier(options)).value;
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @returns The Command.applyEasing helper result
     */
    async applyEasing(options: CommandHelperOptions): Promise<unknown> {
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
     * @returns The Command.duplicateCommands helper result
     */
    async duplicateCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.duplicateCommands(options)).value;
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @returns The Command.filterCommands helper result
     */
    async filterCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.filterCommands(options)).value;
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @returns The Command.flattenCommands helper result
     */
    async flattenCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.flattenCommands(options)).value;
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @returns The Command.mapCommands helper result
     */
    async mapCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.mapCommands(options)).value;
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @returns The Command.mergeCommands helper result
     */
    async mergeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.mergeCommands(options)).value;
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @returns The Command.quantizeCommands helper result
     */
    async quantizeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.quantizeCommands(options)).value;
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @returns The Command.randomizeCommands helper result
     */
    async randomizeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.randomizeCommands(options)).value;
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @returns The Command.removeCommands helper result
     */
    async removeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.removeCommands(options)).value;
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @returns The Command.reverseCommands helper result
     */
    async reverseCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.reverseCommands(options)).value;
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @returns The Command.scaleCommands helper result
     */
    async scaleCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.scaleCommands(options)).value;
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @returns The Command.selectCommands helper result
     */
    async selectCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.selectCommands(options)).value;
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @returns The Command.setEasing helper result
     */
    async setEasing(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.setEasing(options)).value;
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @returns The Command.shiftCommands helper result
     */
    async shiftCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.shiftCommands(options)).value;
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @returns The Command.splitCommands helper result
     */
    async splitCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.splitCommands(options)).value;
    }
}
