import { EasingAPI } from '../../api/EasingAPI';
import type { EasingHelperOptions, HelperOptions } from '../options';
import { isHelperOptions } from '../options';

/**
 * The clean `Easing` client.
 */
export class Easing {
    constructor(private readonly api: EasingAPI) {}

    static instanceOf(value: unknown): value is Easing {
        return value instanceof Easing;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.amplifyBezier helper result
     */
    async amplifyBezier(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.amplifyBezier(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.amplifyEasing helper result
     */
    async amplifyEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.amplifyEasing(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.bezierValue helper result
     */
    async bezierValue(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.bezierValue(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.blendEasing helper result
     */
    async blendEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.blendEasing(options)).value;
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The easing helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The easing helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The easing helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.composeEasing helper result
     */
    async composeEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.composeEasing(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.mirrorEasing helper result
     */
    async mirrorEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.mirrorEasing(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.pingPongEasing helper result
     */
    async pingPongEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.pingPongEasing(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.remapEasing helper result
     */
    async remapEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.remapEasing(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.repeatEasing helper result
     */
    async repeatEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.repeatEasing(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.reverseEasing helper result
     */
    async reverseEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.reverseEasing(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.sampleBezier helper result
     */
    async sampleBezier(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.sampleBezier(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.sampleEasing helper result
     */
    async sampleEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.sampleEasing(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.staggerEasing helper result
     */
    async staggerEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.staggerEasing(options)).value;
    }

    /**
     * An easing helper's typed input.
     *
     * @returns The Easing.stretchEasing helper result
     */
    async stretchEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.stretchEasing(options)).value;
    }
}
