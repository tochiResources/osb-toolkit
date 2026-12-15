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
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @returns The Easing.amplifyBezier helper result
     */
    async amplifyBezier(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.amplifyBezier(options)).value;
    }

    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @returns The Easing.amplifyEasing helper result
     */
    async amplifyEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.amplifyEasing(options)).value;
    }

    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @returns The Easing.bezierValue helper result
     */
    async bezierValue(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.bezierValue(options)).value;
    }

    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @returns The Easing.blendEasing helper result
     */
    async blendEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.blendEasing(options)).value;
    }

    /**
     * Dispatch a raw easing helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The easing helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw easing helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The easing helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw easing helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The easing helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw easing helper by name.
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
     * Compose two easing functions as outer(inner(t)).
     *
     * @returns The Easing.composeEasing helper result
     */
    async composeEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.composeEasing(options)).value;
    }

    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @returns The Easing.mirrorEasing helper result
     */
    async mirrorEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.mirrorEasing(options)).value;
    }

    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @returns The Easing.pingPongEasing helper result
     */
    async pingPongEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.pingPongEasing(options)).value;
    }

    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @returns The Easing.remapEasing helper result
     */
    async remapEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.remapEasing(options)).value;
    }

    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @returns The Easing.repeatEasing helper result
     */
    async repeatEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.repeatEasing(options)).value;
    }

    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @returns The Easing.reverseEasing helper result
     */
    async reverseEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.reverseEasing(options)).value;
    }

    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @returns The Easing.sampleBezier helper result
     */
    async sampleBezier(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.sampleBezier(options)).value;
    }

    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @returns The Easing.sampleEasing helper result
     */
    async sampleEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.sampleEasing(options)).value;
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @returns The Easing.staggerEasing helper result
     */
    async staggerEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.staggerEasing(options)).value;
    }

    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @returns The Easing.stretchEasing helper result
     */
    async stretchEasing(options: EasingHelperOptions = {}): Promise<unknown> {
        return (await this.api.stretchEasing(options)).value;
    }
}
