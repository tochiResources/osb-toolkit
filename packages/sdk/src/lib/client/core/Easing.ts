import { EasingAPI } from '../../api/EasingAPI';
import type { EasingHelperOptions, HelperOptions } from '../options';
import { isHelperOptions } from '../options';

/**
 * The osbClient `Easing` client.
 */
export class Easing {
    /**
     * Creates a new `Easing` client.
     */
    constructor(private readonly api: EasingAPI) {}

    /**
     * Returns whether `value` is a `Easing` instance.
     */
    static instanceOf(value: unknown): value is Easing {
        return value instanceof Easing;
    }

    /**
     * The Easing.amplifyBezier helper result
     *
     * @returns The Easing.amplifyBezier helper result
     */
    async amplifyBezier(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.amplifyBezier(options)).value;
    }

    /**
     * The Easing.amplifyEasing helper result
     *
     * @returns The Easing.amplifyEasing helper result
     */
    async amplifyEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.amplifyEasing(options)).value;
    }

    /**
     * The Easing.bezierValue helper result
     *
     * @returns The Easing.bezierValue helper result
     */
    async bezierValue(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.bezierValue(options)).value;
    }

    /**
     * The Easing.blendEasing helper result
     *
     * @returns The Easing.blendEasing helper result
     */
    async blendEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.blendEasing(options)).value;
    }

    /**
     * The easing helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The easing helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * The easing helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The easing helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * The easing helper result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The easing helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * The easing helper result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The easing helper result
     */
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * The Easing.composeEasing helper result
     *
     * @returns The Easing.composeEasing helper result
     */
    async composeEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.composeEasing(options)).value;
    }

    /**
     * The Easing.mirrorEasing helper result
     *
     * @returns The Easing.mirrorEasing helper result
     */
    async mirrorEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.mirrorEasing(options)).value;
    }

    /**
     * The Easing.pingPongEasing helper result
     *
     * @returns The Easing.pingPongEasing helper result
     */
    async pingPongEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.pingPongEasing(options)).value;
    }

    /**
     * The Easing.remapEasing helper result
     *
     * @returns The Easing.remapEasing helper result
     */
    async remapEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.remapEasing(options)).value;
    }

    /**
     * The Easing.repeatEasing helper result
     *
     * @returns The Easing.repeatEasing helper result
     */
    async repeatEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.repeatEasing(options)).value;
    }

    /**
     * The Easing.reverseEasing helper result
     *
     * @returns The Easing.reverseEasing helper result
     */
    async reverseEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.reverseEasing(options)).value;
    }

    /**
     * The Easing.sampleBezier helper result
     *
     * @returns The Easing.sampleBezier helper result
     */
    async sampleBezier(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.sampleBezier(options)).value;
    }

    /**
     * The Easing.sampleEasing helper result
     *
     * @returns The Easing.sampleEasing helper result
     */
    async sampleEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.sampleEasing(options)).value;
    }

    /**
     * The Easing.staggerEasing helper result
     *
     * @returns The Easing.staggerEasing helper result
     */
    async staggerEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.staggerEasing(options)).value;
    }

    /**
     * The Easing.stretchEasing helper result
     *
     * @returns The Easing.stretchEasing helper result
     */
    async stretchEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.stretchEasing(options)).value;
    }
}
