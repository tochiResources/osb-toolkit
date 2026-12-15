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
     * The Command.alignCommands helper result
     *
     * @returns The Command.alignCommands helper result
     */
    async alignCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.alignCommands(options)).value;
    }

    /**
     * The Command.applyBezier helper result
     *
     * @returns The Command.applyBezier helper result
     */
    async applyBezier(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.applyBezier(options)).value;
    }

    /**
     * The Command.applyEasing helper result
     *
     * @returns The Command.applyEasing helper result
     */
    async applyEasing(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.applyEasing(options)).value;
    }

    /**
     * The command helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The command helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * The command helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The command helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * The command helper result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The command helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * The command helper result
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
     * The Command.duplicateCommands helper result
     *
     * @returns The Command.duplicateCommands helper result
     */
    async duplicateCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.duplicateCommands(options)).value;
    }

    /**
     * The Command.filterCommands helper result
     *
     * @returns The Command.filterCommands helper result
     */
    async filterCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.filterCommands(options)).value;
    }

    /**
     * The Command.flattenCommands helper result
     *
     * @returns The Command.flattenCommands helper result
     */
    async flattenCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.flattenCommands(options)).value;
    }

    /**
     * The Command.mapCommands helper result
     *
     * @returns The Command.mapCommands helper result
     */
    async mapCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.mapCommands(options)).value;
    }

    /**
     * The Command.mergeCommands helper result
     *
     * @returns The Command.mergeCommands helper result
     */
    async mergeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.mergeCommands(options)).value;
    }

    /**
     * The Command.quantizeCommands helper result
     *
     * @returns The Command.quantizeCommands helper result
     */
    async quantizeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.quantizeCommands(options)).value;
    }

    /**
     * The Command.randomizeCommands helper result
     *
     * @returns The Command.randomizeCommands helper result
     */
    async randomizeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.randomizeCommands(options)).value;
    }

    /**
     * The Command.removeCommands helper result
     *
     * @returns The Command.removeCommands helper result
     */
    async removeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.removeCommands(options)).value;
    }

    /**
     * The Command.reverseCommands helper result
     *
     * @returns The Command.reverseCommands helper result
     */
    async reverseCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.reverseCommands(options)).value;
    }

    /**
     * The Command.scaleCommands helper result
     *
     * @returns The Command.scaleCommands helper result
     */
    async scaleCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.scaleCommands(options)).value;
    }

    /**
     * The Command.selectCommands helper result
     *
     * @returns The Command.selectCommands helper result
     */
    async selectCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.selectCommands(options)).value;
    }

    /**
     * The Command.setEasing helper result
     *
     * @returns The Command.setEasing helper result
     */
    async setEasing(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.setEasing(options)).value;
    }

    /**
     * The Command.shiftCommands helper result
     *
     * @returns The Command.shiftCommands helper result
     */
    async shiftCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.shiftCommands(options)).value;
    }

    /**
     * The Command.splitCommands helper result
     *
     * @returns The Command.splitCommands helper result
     */
    async splitCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.splitCommands(options)).value;
    }
}
