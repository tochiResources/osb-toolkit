import { ColorAPI } from '../../api/ColorAPI';
import type { ColorOptions, HelperOptions } from '../options';
import { isHelperOptions } from '../options';

/**
 * The clean `Color` client.
 */
export class Color {
    constructor(private readonly api: ColorAPI) {}

    static instanceOf(value: unknown): value is Color {
        return value instanceof Color;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.adjustHue helper result
     */
    async adjustHue(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.adjustHue(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.apply helper result
     */
    async apply(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.apply(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.applyChannel(options)).value;
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The color helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The color helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The color helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.complement helper result
     */
    async complement(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.complement(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.darken helper result
     */
    async darken(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.darken(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.desaturate helper result
     */
    async desaturate(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.desaturate(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.fade helper result
     */
    async fade(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fade(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.fadeIn helper result
     */
    async fadeIn(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fadeIn(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.fadeOut helper result
     */
    async fadeOut(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fadeOut(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.fromSpace helper result
     */
    async fromSpace(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fromSpace(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.gradient helper result
     */
    async gradient(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.gradient(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.gradientChannel helper result
     */
    async gradientChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.gradientChannel(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.grayscale helper result
     */
    async grayscale(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.grayscale(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.invert helper result
     */
    async invert(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.invert(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.lighten helper result
     */
    async lighten(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.lighten(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.mix helper result
     */
    async mix(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.mix(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.offset helper result
     */
    async offset(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.offset(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.offsetChannel helper result
     */
    async offsetChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.offsetChannel(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.opacify helper result
     */
    async opacify(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.opacify(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.randomize helper result
     */
    async randomize(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.randomize(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.randomizeChannel helper result
     */
    async randomizeChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.randomizeChannel(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.rotateHue helper result
     */
    async rotateHue(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.rotateHue(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.saturate helper result
     */
    async saturate(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.saturate(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.scale helper result
     */
    async scale(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.scale(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.scaleChannel helper result
     */
    async scaleChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.scaleChannel(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.setComponent helper result
     */
    async setComponent(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.setComponent(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.shade helper result
     */
    async shade(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.shade(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.tint helper result
     */
    async tint(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.tint(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.toSpace helper result
     */
    async toSpace(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.toSpace(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.transparentize helper result
     */
    async transparentize(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.transparentize(options)).value;
    }

    /**
     * A color helper's typed input.
     *
     * @returns The Color.withAlpha helper result
     */
    async withAlpha(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.withAlpha(options)).value;
    }
}
