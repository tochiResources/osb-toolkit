import { ColorAPI } from '../../api/ColorAPI';
import type { ColorOptions, HelperOptions } from '../options';
import { isHelperOptions } from '../options';

/**
 * The osbClient `Color` client.
 */
export class Color {
    /**
     * Creates a new `Color` client.
     */
    constructor(private readonly api: ColorAPI) {}

    /**
     * Returns whether `value` is a `Color` instance.
     */
    static instanceOf(value: unknown): value is Color {
        return value instanceof Color;
    }

    /**
     * The Color.adjustHue helper result
     *
     * @returns The Color.adjustHue helper result
     */
    async adjustHue(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.adjustHue(options)).value;
    }

    /**
     * The Color.apply helper result
     *
     * @returns The Color.apply helper result
     */
    async apply(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.apply(options)).value;
    }

    /**
     * The Color.applyChannel helper result
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.applyChannel(options)).value;
    }

    /**
     * The color helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The color helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * The color helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The color helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * The color helper result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The color helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * The color helper result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The color helper result
     */
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * The Color.complement helper result
     *
     * @returns The Color.complement helper result
     */
    async complement(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.complement(options)).value;
    }

    /**
     * The Color.darken helper result
     *
     * @returns The Color.darken helper result
     */
    async darken(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.darken(options)).value;
    }

    /**
     * The Color.desaturate helper result
     *
     * @returns The Color.desaturate helper result
     */
    async desaturate(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.desaturate(options)).value;
    }

    /**
     * The Color.fade helper result
     *
     * @returns The Color.fade helper result
     */
    async fade(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fade(options)).value;
    }

    /**
     * The Color.fadeIn helper result
     *
     * @returns The Color.fadeIn helper result
     */
    async fadeIn(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fadeIn(options)).value;
    }

    /**
     * The Color.fadeOut helper result
     *
     * @returns The Color.fadeOut helper result
     */
    async fadeOut(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fadeOut(options)).value;
    }

    /**
     * The Color.fromSpace helper result
     *
     * @returns The Color.fromSpace helper result
     */
    async fromSpace(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fromSpace(options)).value;
    }

    /**
     * The Color.gradient helper result
     *
     * @returns The Color.gradient helper result
     */
    async gradient(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.gradient(options)).value;
    }

    /**
     * The Color.gradientChannel helper result
     *
     * @returns The Color.gradientChannel helper result
     */
    async gradientChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.gradientChannel(options)).value;
    }

    /**
     * The Color.grayscale helper result
     *
     * @returns The Color.grayscale helper result
     */
    async grayscale(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.grayscale(options)).value;
    }

    /**
     * The Color.invert helper result
     *
     * @returns The Color.invert helper result
     */
    async invert(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.invert(options)).value;
    }

    /**
     * The Color.lighten helper result
     *
     * @returns The Color.lighten helper result
     */
    async lighten(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.lighten(options)).value;
    }

    /**
     * The Color.mix helper result
     *
     * @returns The Color.mix helper result
     */
    async mix(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.mix(options)).value;
    }

    /**
     * The Color.offset helper result
     *
     * @returns The Color.offset helper result
     */
    async offset(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.offset(options)).value;
    }

    /**
     * The Color.offsetChannel helper result
     *
     * @returns The Color.offsetChannel helper result
     */
    async offsetChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.offsetChannel(options)).value;
    }

    /**
     * The Color.opacify helper result
     *
     * @returns The Color.opacify helper result
     */
    async opacify(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.opacify(options)).value;
    }

    /**
     * The Color.randomize helper result
     *
     * @returns The Color.randomize helper result
     */
    async randomize(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.randomize(options)).value;
    }

    /**
     * The Color.randomizeChannel helper result
     *
     * @returns The Color.randomizeChannel helper result
     */
    async randomizeChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.randomizeChannel(options)).value;
    }

    /**
     * The Color.rotateHue helper result
     *
     * @returns The Color.rotateHue helper result
     */
    async rotateHue(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.rotateHue(options)).value;
    }

    /**
     * The Color.saturate helper result
     *
     * @returns The Color.saturate helper result
     */
    async saturate(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.saturate(options)).value;
    }

    /**
     * The Color.scale helper result
     *
     * @returns The Color.scale helper result
     */
    async scale(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.scale(options)).value;
    }

    /**
     * The Color.scaleChannel helper result
     *
     * @returns The Color.scaleChannel helper result
     */
    async scaleChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.scaleChannel(options)).value;
    }

    /**
     * The Color.setComponent helper result
     *
     * @returns The Color.setComponent helper result
     */
    async setComponent(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.setComponent(options)).value;
    }

    /**
     * The Color.shade helper result
     *
     * @returns The Color.shade helper result
     */
    async shade(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.shade(options)).value;
    }

    /**
     * The Color.tint helper result
     *
     * @returns The Color.tint helper result
     */
    async tint(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.tint(options)).value;
    }

    /**
     * The Color.toSpace helper result
     *
     * @returns The Color.toSpace helper result
     */
    async toSpace(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.toSpace(options)).value;
    }

    /**
     * The Color.transparentize helper result
     *
     * @returns The Color.transparentize helper result
     */
    async transparentize(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.transparentize(options)).value;
    }

    /**
     * The Color.withAlpha helper result
     *
     * @returns The Color.withAlpha helper result
     */
    async withAlpha(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.withAlpha(options)).value;
    }
}
