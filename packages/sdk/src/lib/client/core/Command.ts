import { CommandAPI } from '../../api/CommandAPI';
import type { CommandHelperOptions, HelperOptions } from '../options';
import { isHelperOptions } from '../options';

/**
 * The clean `Command` client.
 */
export class Command {
    constructor(private readonly api: CommandAPI) {}

    static instanceOf(value: unknown): value is Command {
        return value instanceof Command;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.alignCommands helper result
     */
    async alignCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.alignCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.applyBezier helper result
     */
    async applyBezier(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.applyBezier(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.applyEasing helper result
     */
    async applyEasing(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.applyEasing(options)).value;
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The command helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The command helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The command helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.duplicateCommands helper result
     */
    async duplicateCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.duplicateCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.filterCommands helper result
     */
    async filterCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.filterCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.flattenCommands helper result
     */
    async flattenCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.flattenCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.mapCommands helper result
     */
    async mapCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.mapCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.mergeCommands helper result
     */
    async mergeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.mergeCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.quantizeCommands helper result
     */
    async quantizeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.quantizeCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.randomizeCommands helper result
     */
    async randomizeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.randomizeCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.removeCommands helper result
     */
    async removeCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.removeCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.reverseCommands helper result
     */
    async reverseCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.reverseCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.scaleCommands helper result
     */
    async scaleCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.scaleCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.selectCommands helper result
     */
    async selectCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.selectCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.setEasing helper result
     */
    async setEasing(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.setEasing(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.shiftCommands helper result
     */
    async shiftCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.shiftCommands(options)).value;
    }

    /**
     * A 2D command helper's typed input.
     *
     * @returns The Command.splitCommands helper result
     */
    async splitCommands(options: CommandHelperOptions): Promise<unknown> {
        return (await this.api.splitCommands(options)).value;
    }
}
