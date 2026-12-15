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
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The Color.adjustHue helper result
     */
    async adjustHue(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.adjustHue(options)).value;
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @returns The Color.apply helper result
     */
    async apply(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.apply(options)).value;
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.applyChannel(options)).value;
    }

    /**
     * Dispatch a raw color helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The color helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw color helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The color helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw color helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The color helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw color helper by name.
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
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @returns The Color.complement helper result
     */
    async complement(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.complement(options)).value;
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @returns The Color.darken helper result
     */
    async darken(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.darken(options)).value;
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @returns The Color.desaturate helper result
     */
    async desaturate(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.desaturate(options)).value;
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @returns The Color.fade helper result
     */
    async fade(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fade(options)).value;
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @returns The Color.fadeIn helper result
     */
    async fadeIn(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fadeIn(options)).value;
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @returns The Color.fadeOut helper result
     */
    async fadeOut(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fadeOut(options)).value;
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @returns The Color.fromSpace helper result
     */
    async fromSpace(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.fromSpace(options)).value;
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @returns The Color.gradient helper result
     */
    async gradient(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.gradient(options)).value;
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @returns The Color.gradientChannel helper result
     */
    async gradientChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.gradientChannel(options)).value;
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @returns The Color.grayscale helper result
     */
    async grayscale(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.grayscale(options)).value;
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @returns The Color.invert helper result
     */
    async invert(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.invert(options)).value;
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @returns The Color.lighten helper result
     */
    async lighten(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.lighten(options)).value;
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @returns The Color.mix helper result
     */
    async mix(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.mix(options)).value;
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @returns The Color.offset helper result
     */
    async offset(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.offset(options)).value;
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @returns The Color.offsetChannel helper result
     */
    async offsetChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.offsetChannel(options)).value;
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @returns The Color.opacify helper result
     */
    async opacify(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.opacify(options)).value;
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @returns The Color.randomize helper result
     */
    async randomize(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.randomize(options)).value;
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @returns The Color.randomizeChannel helper result
     */
    async randomizeChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.randomizeChannel(options)).value;
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The Color.rotateHue helper result
     */
    async rotateHue(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.rotateHue(options)).value;
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @returns The Color.saturate helper result
     */
    async saturate(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.saturate(options)).value;
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @returns The Color.scale helper result
     */
    async scale(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.scale(options)).value;
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @returns The Color.scaleChannel helper result
     */
    async scaleChannel(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.scaleChannel(options)).value;
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @returns The Color.setComponent helper result
     */
    async setComponent(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.setComponent(options)).value;
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @returns The Color.shade helper result
     */
    async shade(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.shade(options)).value;
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @returns The Color.tint helper result
     */
    async tint(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.tint(options)).value;
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @returns The Color.toSpace helper result
     */
    async toSpace(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.toSpace(options)).value;
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @returns The Color.transparentize helper result
     */
    async transparentize(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.transparentize(options)).value;
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @returns The Color.withAlpha helper result
     */
    async withAlpha(options: ColorOptions = {}): Promise<unknown> {
        return (await this.api.withAlpha(options)).value;
    }
}
