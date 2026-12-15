import { KeyframeAPI } from '../../api/KeyframeAPI';
import type { HelperOptions, KeyframeOptions } from '../options';
import { isHelperOptions } from '../options';

/**
 * The osbClient `Keyframe` client.
 */
export class Keyframe {
    /**
     * Creates a new `Keyframe` client.
     */
    constructor(private readonly api: KeyframeAPI) {}

    /**
     * Returns whether `value` is a `Keyframe` instance.
     */
    static instanceOf(value: unknown): value is Keyframe {
        return value instanceof Keyframe;
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @returns The Keyframe.alignKeyframes helper result
     */
    async alignKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.alignKeyframes(options)).value;
    }

    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The keyframe helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The keyframe helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe helper result
     */
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @returns The Keyframe.easeKeyframes helper result
     */
    async easeKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.easeKeyframes(options)).value;
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @returns The Keyframe.flatten helper result
     */
    async flatten(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.flatten(options)).value;
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.loopKeyframes(options)).value;
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @returns The Keyframe.mergeKeyframes helper result
     */
    async mergeKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.mergeKeyframes(options)).value;
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @returns The Keyframe.mirror helper result
     */
    async mirror(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.mirror(options)).value;
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @returns The Keyframe.offsetKeyframes helper result
     */
    async offsetKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.offsetKeyframes(options)).value;
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @returns The Keyframe.pulse helper result
     */
    async pulse(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.pulse(options)).value;
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @returns The Keyframe.randomize helper result
     */
    async randomize(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.randomize(options)).value;
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.repeatKeyframes(options)).value;
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @returns The Keyframe.resampleKeyframes helper result
     */
    async resampleKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.resampleKeyframes(options)).value;
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @returns The Keyframe.reverseKeyframes helper result
     */
    async reverseKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.reverseKeyframes(options)).value;
    }

    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @returns The Keyframe.scaleKeyframes helper result
     */
    async scaleKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.scaleKeyframes(options)).value;
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @returns The Keyframe.scatter helper result
     */
    async scatter(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.scatter(options)).value;
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @returns The Keyframe.simplifyKeyframes helper result
     */
    async simplifyKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.simplifyKeyframes(options)).value;
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @returns The Keyframe.smoothKeyframes helper result
     */
    async smoothKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.smoothKeyframes(options)).value;
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @returns The Keyframe.stagger helper result
     */
    async stagger(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.stagger(options)).value;
    }
}
