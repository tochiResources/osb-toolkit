import { HelpersAPI } from '../../api/HelpersAPI';
import type { HelperOptions } from '../options';
import { isHelperOptions } from '../options';

/**
 * The osbClient `Helpers` client.
 */
export class Helpers {
    /**
     * Creates a new `Helpers` client.
     */
    constructor(private readonly api: HelpersAPI) {}

    /**
     * Returns whether `value` is a `Helpers` instance.
     */
    static instanceOf(value: unknown): value is Helpers {
        return value instanceof Helpers;
    }

    /**
     * The shared motion-graphics helper's result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The shared motion-graphics helper's result
     */
    async call(name: string): Promise<unknown>;
    /**
     * The shared motion-graphics helper's result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The shared motion-graphics helper's result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * The shared motion-graphics helper's result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The shared motion-graphics helper's result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * The shared motion-graphics helper's result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The shared motion-graphics helper's result
     */
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * The helper's result (a command list or scalar)
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The helper's result (a command list or scalar)
     */
    async commands(name: string): Promise<unknown>;
    /**
     * The helper's result (a command list or scalar)
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The helper's result (a command list or scalar)
     */
    async commands(name: string, input: unknown): Promise<unknown>;
    /**
     * The helper's result (a command list or scalar)
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The helper's result (a command list or scalar)
     */
    async commands(options: HelperOptions): Promise<unknown>;
    /**
     * The helper's result (a command list or scalar)
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The helper's result (a command list or scalar)
     */
    async commands(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.commands(options)).value;
    }

    /**
     * The helper's result (a keyframe channel or vectors)
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The helper's result (a keyframe channel or vectors)
     */
    async keyframes(name: string): Promise<unknown>;
    /**
     * The helper's result (a keyframe channel or vectors)
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The helper's result (a keyframe channel or vectors)
     */
    async keyframes(name: string, input: unknown): Promise<unknown>;
    /**
     * The helper's result (a keyframe channel or vectors)
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The helper's result (a keyframe channel or vectors)
     */
    async keyframes(options: HelperOptions): Promise<unknown>;
    /**
     * The helper's result (a keyframe channel or vectors)
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The helper's result (a keyframe channel or vectors)
     */
    async keyframes(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.keyframes(options)).value;
    }
}
