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
     * The Keyframe.alignKeyframes helper result
     *
     * @returns The Keyframe.alignKeyframes helper result
     */
    async alignKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.alignKeyframes(options)).value;
    }

    /**
     * The keyframe helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The keyframe helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * The keyframe helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The keyframe helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * The keyframe helper result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * The keyframe helper result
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
     * The Keyframe.easeKeyframes helper result
     *
     * @returns The Keyframe.easeKeyframes helper result
     */
    async easeKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.easeKeyframes(options)).value;
    }

    /**
     * The Keyframe.flatten helper result
     *
     * @returns The Keyframe.flatten helper result
     */
    async flatten(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.flatten(options)).value;
    }

    /**
     * The Keyframe.loopKeyframes helper result
     *
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.loopKeyframes(options)).value;
    }

    /**
     * The Keyframe.mergeKeyframes helper result
     *
     * @returns The Keyframe.mergeKeyframes helper result
     */
    async mergeKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.mergeKeyframes(options)).value;
    }

    /**
     * The Keyframe.mirror helper result
     *
     * @returns The Keyframe.mirror helper result
     */
    async mirror(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.mirror(options)).value;
    }

    /**
     * The Keyframe.offsetKeyframes helper result
     *
     * @returns The Keyframe.offsetKeyframes helper result
     */
    async offsetKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.offsetKeyframes(options)).value;
    }

    /**
     * The Keyframe.pulse helper result
     *
     * @returns The Keyframe.pulse helper result
     */
    async pulse(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.pulse(options)).value;
    }

    /**
     * The Keyframe.randomize helper result
     *
     * @returns The Keyframe.randomize helper result
     */
    async randomize(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.randomize(options)).value;
    }

    /**
     * The Keyframe.repeatKeyframes helper result
     *
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.repeatKeyframes(options)).value;
    }

    /**
     * The Keyframe.resampleKeyframes helper result
     *
     * @returns The Keyframe.resampleKeyframes helper result
     */
    async resampleKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.resampleKeyframes(options)).value;
    }

    /**
     * The Keyframe.reverseKeyframes helper result
     *
     * @returns The Keyframe.reverseKeyframes helper result
     */
    async reverseKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.reverseKeyframes(options)).value;
    }

    /**
     * The Keyframe.scaleKeyframes helper result
     *
     * @returns The Keyframe.scaleKeyframes helper result
     */
    async scaleKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.scaleKeyframes(options)).value;
    }

    /**
     * The Keyframe.scatter helper result
     *
     * @returns The Keyframe.scatter helper result
     */
    async scatter(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.scatter(options)).value;
    }

    /**
     * The Keyframe.simplifyKeyframes helper result
     *
     * @returns The Keyframe.simplifyKeyframes helper result
     */
    async simplifyKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.simplifyKeyframes(options)).value;
    }

    /**
     * The Keyframe.smoothKeyframes helper result
     *
     * @returns The Keyframe.smoothKeyframes helper result
     */
    async smoothKeyframes(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.smoothKeyframes(options)).value;
    }

    /**
     * The Keyframe.stagger helper result
     *
     * @returns The Keyframe.stagger helper result
     */
    async stagger(options: KeyframeOptions = {}): Promise<unknown> {
        return (await this.api.stagger(options)).value;
    }
}
