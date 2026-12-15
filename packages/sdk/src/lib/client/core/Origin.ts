import { OriginAPI } from '../../api/OriginAPI';
import type { HelperOptions, OriginHelperOptions } from '../options';
import { isHelperOptions } from '../options';

/**
 * The osbClient `Origin` client.
 */
export class Origin {
    /**
     * Creates a new `Origin` client.
     */
    constructor(private readonly api: OriginAPI) {}

    /**
     * Returns whether `value` is a `Origin` instance.
     */
    static instanceOf(value: unknown): value is Origin {
        return value instanceof Origin;
    }

    /**
     * The origin helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The origin helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * The origin helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The origin helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * The origin helper result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The origin helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * The origin helper result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The origin helper result
     */
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * The Origin.getOriginVector helper result
     *
     * @returns The Origin.getOriginVector helper result
     */
    async getOriginVector(options: OriginHelperOptions = {}): Promise<unknown> {
        return (await this.api.getOriginVector(options)).value;
    }

    /**
     * The Origin.inScreenBounds helper result
     *
     * @returns The Origin.inScreenBounds helper result
     */
    async inScreenBounds(options: OriginHelperOptions = {}): Promise<unknown> {
        return (await this.api.inScreenBounds(options)).value;
    }

    /**
     * The Origin.resolveAnchor helper result
     *
     * @returns The Origin.resolveAnchor helper result
     */
    async resolveAnchor(options: OriginHelperOptions = {}): Promise<unknown> {
        return (await this.api.resolveAnchor(options)).value;
    }

    /**
     * The Origin.resolveAnchor3d helper result
     *
     * @returns The Origin.resolveAnchor3d helper result
     */
    async resolveAnchor3d(options: OriginHelperOptions = {}): Promise<unknown> {
        return (await this.api.resolveAnchor3d(options)).value;
    }
}
