import { OriginAPI } from '../../api/OriginAPI';
import type { HelperOptions, OriginHelperOptions } from '../options';
import { isHelperOptions } from '../options';

/**
 * The clean `Origin` client.
 */
export class Origin {
    constructor(private readonly api: OriginAPI) {}

    static instanceOf(value: unknown): value is Origin {
        return value instanceof Origin;
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The origin helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The origin helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The origin helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * An origin helper's typed input.
     *
     * @returns The Origin.getOriginVector helper result
     */
    async getOriginVector(options: OriginHelperOptions = {}): Promise<unknown> {
        return (await this.api.getOriginVector(options)).value;
    }

    /**
     * An origin helper's typed input.
     *
     * @returns The Origin.inScreenBounds helper result
     */
    async inScreenBounds(options: OriginHelperOptions = {}): Promise<unknown> {
        return (await this.api.inScreenBounds(options)).value;
    }

    /**
     * An origin helper's typed input.
     *
     * @returns The Origin.resolveAnchor helper result
     */
    async resolveAnchor(options: OriginHelperOptions = {}): Promise<unknown> {
        return (await this.api.resolveAnchor(options)).value;
    }

    /**
     * An origin helper's typed input.
     *
     * @returns The Origin.resolveAnchor3d helper result
     */
    async resolveAnchor3d(options: OriginHelperOptions = {}): Promise<unknown> {
        return (await this.api.resolveAnchor3d(options)).value;
    }
}
