import { KeyframeAPI } from '../../api/KeyframeAPI';
import type { HelperOptions } from '../options';
import { isHelperOptions } from '../options';

/**
 * The clean `Keyframe` client.
 */
export class Keyframe {
    constructor(private readonly api: KeyframeAPI) {}

    static instanceOf(value: unknown): value is Keyframe {
        return value instanceof Keyframe;
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The keyframe helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The keyframe helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }
}
