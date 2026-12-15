import { ColorAPI } from '../../api/ColorAPI';
import type { Channel2d } from '../../models/Channel2d';
import type { Color4 } from '../../models/Color4';
import type { ColorStopInput } from '../../models/ColorStopInput';
import type { ColorAdjustHueOptions, ColorApplyChannelOptions, ColorApplyOptions, ColorComplementOptions, ColorDarkenOptions, ColorDesaturateOptions, ColorFadeInOptions, ColorFadeOptions, ColorFadeOutOptions, ColorFromSpaceOptions, ColorGradientChannelOptions, ColorGradientOptions, ColorGrayscaleOptions, ColorInvertOptions, ColorLightenOptions, ColorMixOptions, ColorOffsetChannelOptions, ColorOffsetOptions, ColorOpacifyOptions, ColorRandomizeChannelOptions, ColorRandomizeOptions, ColorRotateHueOptions, ColorSaturateOptions, ColorScaleChannelOptions, ColorScaleOptions, ColorSetComponentOptions, ColorShadeOptions, ColorTintOptions, ColorToSpaceOptions, ColorTransparentizeOptions, ColorWithAlphaOptions, HelperOptions } from '../options';
import { isColorAdjustHueOptions, isColorApplyChannelOptions, isColorApplyOptions, isColorComplementOptions, isColorDarkenOptions, isColorDesaturateOptions, isColorFadeInOptions, isColorFadeOptions, isColorFadeOutOptions, isColorFromSpaceOptions, isColorGradientChannelOptions, isColorGradientOptions, isColorGrayscaleOptions, isColorInvertOptions, isColorLightenOptions, isColorMixOptions, isColorOffsetChannelOptions, isColorOffsetOptions, isColorOpacifyOptions, isColorRandomizeChannelOptions, isColorRandomizeOptions, isColorRotateHueOptions, isColorSaturateOptions, isColorScaleChannelOptions, isColorScaleOptions, isColorSetComponentOptions, isColorShadeOptions, isColorTintOptions, isColorToSpaceOptions, isColorTransparentizeOptions, isColorWithAlphaOptions, isHelperOptions } from '../options';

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
     * @param color The input color.
     * @param degrees The hue rotation in degrees.
     *
     * @returns The Color.adjustHue helper result
     */
    async adjustHue(color: Color4, degrees: number): Promise<Color4>;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options A `Color.adjustHue` request.
     *
     * @returns The Color.adjustHue helper result
     */
    async adjustHue(options: ColorAdjustHueOptions): Promise<Color4>;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options A `Color.adjustHue` request.
     *
     * @returns The Color.adjustHue helper result
     */
    async adjustHue(optionsOrColor?: ColorAdjustHueOptions | Color4, degrees?: number): Promise<Color4> {
        const options: ColorAdjustHueOptions = isColorAdjustHueOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, degrees: degrees } as ColorAdjustHueOptions);
        return (await this.api.adjustHue(options)).value;
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     *
     * @returns The Color.apply helper result
     */
    async apply(color: Color4, op: string): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     *
     * @returns The Color.apply helper result
     */
    async apply(color: Color4, op: string, alpha: number | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     *
     * @returns The Color.apply helper result
     */
    async apply(color: Color4, op: string, alpha: number | null, amount: number | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     *
     * @returns The Color.apply helper result
     */
    async apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     *
     * @returns The Color.apply helper result
     */
    async apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     *
     * @returns The Color.apply helper result
     */
    async apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     *
     * @returns The Color.apply helper result
     */
    async apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     * @param value The component value.
     *
     * @returns The Color.apply helper result
     */
    async apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null, value: number | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     * @param value The component value.
     * @param weight The mixing weight.
     *
     * @returns The Color.apply helper result
     */
    async apply(color: Color4, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null, value: number | null, weight: number | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param options A `Color.apply` request.
     *
     * @returns The Color.apply helper result
     */
    async apply(options: ColorApplyOptions): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param options A `Color.apply` request.
     *
     * @returns The Color.apply helper result
     */
    async apply(optionsOrColor?: ColorApplyOptions | Color4, op?: string, alpha?: number | null, amount?: number | null, component?: number | null, degrees?: number | null, other?: Color4 | null, space?: string | null, value?: number | null, weight?: number | null): Promise<Color4> {
        const options: ColorApplyOptions = isColorApplyOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, op: op, alpha: alpha, amount: amount, component: component, degrees: degrees, other: other, space: space, value: value, weight: weight } as ColorApplyOptions);
        return (await this.api.apply(options)).value;
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(channel: Channel2d, op: string): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(channel: Channel2d, op: string, alpha: number | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     * @param value The component value.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null, value: number | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     * @param value The component value.
     * @param weight The mixing weight.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(channel: Channel2d, op: string, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: string | null, value: number | null, weight: number | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param options A `Color.applyChannel` request.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(options: ColorApplyChannelOptions): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param options A `Color.applyChannel` request.
     *
     * @returns The Color.applyChannel helper result
     */
    async applyChannel(optionsOrChannel?: ColorApplyChannelOptions | Channel2d, op?: string, alpha?: number | null, amount?: number | null, component?: number | null, degrees?: number | null, other?: Color4 | null, space?: string | null, value?: number | null, weight?: number | null): Promise<Channel2d> {
        const options: ColorApplyChannelOptions = isColorApplyChannelOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, op: op, alpha: alpha, amount: amount, component: component, degrees: degrees, other: other, space: space, value: value, weight: weight } as ColorApplyChannelOptions);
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
     * @param color The input color.
     *
     * @returns The Color.complement helper result
     */
    async complement(color: Color4): Promise<Color4>;
    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param options A `Color.complement` request.
     *
     * @returns The Color.complement helper result
     */
    async complement(options: ColorComplementOptions): Promise<Color4>;
    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param options A `Color.complement` request.
     *
     * @returns The Color.complement helper result
     */
    async complement(optionsOrColor?: ColorComplementOptions | Color4): Promise<Color4> {
        const options: ColorComplementOptions = isColorComplementOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor } as ColorComplementOptions);
        return (await this.api.complement(options)).value;
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The Color.darken helper result
     */
    async darken(amount: number, color: Color4): Promise<Color4>;
    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param options A `Color.darken` request.
     *
     * @returns The Color.darken helper result
     */
    async darken(options: ColorDarkenOptions): Promise<Color4>;
    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param options A `Color.darken` request.
     *
     * @returns The Color.darken helper result
     */
    async darken(optionsOrAmount?: ColorDarkenOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorDarkenOptions = isColorDarkenOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorDarkenOptions);
        return (await this.api.darken(options)).value;
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The Color.desaturate helper result
     */
    async desaturate(amount: number, color: Color4): Promise<Color4>;
    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param options A `Color.desaturate` request.
     *
     * @returns The Color.desaturate helper result
     */
    async desaturate(options: ColorDesaturateOptions): Promise<Color4>;
    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param options A `Color.desaturate` request.
     *
     * @returns The Color.desaturate helper result
     */
    async desaturate(optionsOrAmount?: ColorDesaturateOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorDesaturateOptions = isColorDesaturateOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorDesaturateOptions);
        return (await this.api.desaturate(options)).value;
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param color The input color.
     *
     * @returns The Color.fade helper result
     */
    async fade(alpha: number, color: Color4): Promise<Color4>;
    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param options A `Color.fade` request.
     *
     * @returns The Color.fade helper result
     */
    async fade(options: ColorFadeOptions): Promise<Color4>;
    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param options A `Color.fade` request.
     *
     * @returns The Color.fade helper result
     */
    async fade(optionsOrAlpha?: ColorFadeOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorFadeOptions = isColorFadeOptions(optionsOrAlpha)
            ? optionsOrAlpha
            : ({ alpha: optionsOrAlpha, color: color } as ColorFadeOptions);
        return (await this.api.fade(options)).value;
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The Color.fadeIn helper result
     */
    async fadeIn(amount: number, color: Color4): Promise<Color4>;
    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param options A `Color.fadeIn` request.
     *
     * @returns The Color.fadeIn helper result
     */
    async fadeIn(options: ColorFadeInOptions): Promise<Color4>;
    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param options A `Color.fadeIn` request.
     *
     * @returns The Color.fadeIn helper result
     */
    async fadeIn(optionsOrAmount?: ColorFadeInOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorFadeInOptions = isColorFadeInOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorFadeInOptions);
        return (await this.api.fadeIn(options)).value;
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The Color.fadeOut helper result
     */
    async fadeOut(amount: number, color: Color4): Promise<Color4>;
    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param options A `Color.fadeOut` request.
     *
     * @returns The Color.fadeOut helper result
     */
    async fadeOut(options: ColorFadeOutOptions): Promise<Color4>;
    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param options A `Color.fadeOut` request.
     *
     * @returns The Color.fadeOut helper result
     */
    async fadeOut(optionsOrAmount?: ColorFadeOutOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorFadeOutOptions = isColorFadeOutOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorFadeOutOptions);
        return (await this.api.fadeOut(options)).value;
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param value The color components in the source space.
     *
     * @returns The Color.fromSpace helper result
     */
    async fromSpace(value: number[]): Promise<Color4>;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param value The color components in the source space.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.fromSpace helper result
     */
    async fromSpace(value: number[], space: string | null): Promise<Color4>;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param options A `Color.fromSpace` request.
     *
     * @returns The Color.fromSpace helper result
     */
    async fromSpace(options: ColorFromSpaceOptions): Promise<Color4>;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param options A `Color.fromSpace` request.
     *
     * @returns The Color.fromSpace helper result
     */
    async fromSpace(optionsOrValue?: ColorFromSpaceOptions | number[], space?: string | null): Promise<Color4> {
        const options: ColorFromSpaceOptions = isColorFromSpaceOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue, space: space } as ColorFromSpaceOptions);
        return (await this.api.fromSpace(options)).value;
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     *
     * @returns The Color.gradient helper result
     */
    async gradient(stops: ColorStopInput[], t: number): Promise<Color4>;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     * @param repeat Whether the gradient repeats.
     *
     * @returns The Color.gradient helper result
     */
    async gradient(stops: ColorStopInput[], t: number, repeat: boolean | null): Promise<Color4>;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     * @param repeat Whether the gradient repeats.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.gradient helper result
     */
    async gradient(stops: ColorStopInput[], t: number, repeat: boolean | null, space: string | null): Promise<Color4>;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param options A `Color.gradient` request.
     *
     * @returns The Color.gradient helper result
     */
    async gradient(options: ColorGradientOptions): Promise<Color4>;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param options A `Color.gradient` request.
     *
     * @returns The Color.gradient helper result
     */
    async gradient(optionsOrStops?: ColorGradientOptions | ColorStopInput[], t?: number, repeat?: boolean | null, space?: string | null): Promise<Color4> {
        const options: ColorGradientOptions = isColorGradientOptions(optionsOrStops)
            ? optionsOrStops
            : ({ stops: optionsOrStops, t: t, repeat: repeat, space: space } as ColorGradientOptions);
        return (await this.api.gradient(options)).value;
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     *
     * @returns The Color.gradientChannel helper result
     */
    async gradientChannel(stops: ColorStopInput[]): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     *
     * @returns The Color.gradientChannel helper result
     */
    async gradientChannel(stops: ColorStopInput[], count: number | null): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     * @param end The range end.
     *
     * @returns The Color.gradientChannel helper result
     */
    async gradientChannel(stops: ColorStopInput[], count: number | null, end: number | null): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     * @param end The range end.
     * @param repeat Whether the gradient repeats.
     *
     * @returns The Color.gradientChannel helper result
     */
    async gradientChannel(stops: ColorStopInput[], count: number | null, end: number | null, repeat: boolean | null): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     * @param end The range end.
     * @param repeat Whether the gradient repeats.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.gradientChannel helper result
     */
    async gradientChannel(stops: ColorStopInput[], count: number | null, end: number | null, repeat: boolean | null, space: string | null): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     * @param end The range end.
     * @param repeat Whether the gradient repeats.
     * @param space The color space (default `rgb`).
     * @param start The range start.
     *
     * @returns The Color.gradientChannel helper result
     */
    async gradientChannel(stops: ColorStopInput[], count: number | null, end: number | null, repeat: boolean | null, space: string | null, start: number | null): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param options A `Color.gradientChannel` request.
     *
     * @returns The Color.gradientChannel helper result
     */
    async gradientChannel(options: ColorGradientChannelOptions): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param options A `Color.gradientChannel` request.
     *
     * @returns The Color.gradientChannel helper result
     */
    async gradientChannel(optionsOrStops?: ColorGradientChannelOptions | ColorStopInput[], count?: number | null, end?: number | null, repeat?: boolean | null, space?: string | null, start?: number | null): Promise<Channel2d> {
        const options: ColorGradientChannelOptions = isColorGradientChannelOptions(optionsOrStops)
            ? optionsOrStops
            : ({ stops: optionsOrStops, count: count, end: end, repeat: repeat, space: space, start: start } as ColorGradientChannelOptions);
        return (await this.api.gradientChannel(options)).value;
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param color The input color.
     *
     * @returns The Color.grayscale helper result
     */
    async grayscale(color: Color4): Promise<Color4>;
    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param options A `Color.grayscale` request.
     *
     * @returns The Color.grayscale helper result
     */
    async grayscale(options: ColorGrayscaleOptions): Promise<Color4>;
    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param options A `Color.grayscale` request.
     *
     * @returns The Color.grayscale helper result
     */
    async grayscale(optionsOrColor?: ColorGrayscaleOptions | Color4): Promise<Color4> {
        const options: ColorGrayscaleOptions = isColorGrayscaleOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor } as ColorGrayscaleOptions);
        return (await this.api.grayscale(options)).value;
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param color The input color.
     *
     * @returns The Color.invert helper result
     */
    async invert(color: Color4): Promise<Color4>;
    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param options A `Color.invert` request.
     *
     * @returns The Color.invert helper result
     */
    async invert(options: ColorInvertOptions): Promise<Color4>;
    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param options A `Color.invert` request.
     *
     * @returns The Color.invert helper result
     */
    async invert(optionsOrColor?: ColorInvertOptions | Color4): Promise<Color4> {
        const options: ColorInvertOptions = isColorInvertOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor } as ColorInvertOptions);
        return (await this.api.invert(options)).value;
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The Color.lighten helper result
     */
    async lighten(amount: number, color: Color4): Promise<Color4>;
    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param options A `Color.lighten` request.
     *
     * @returns The Color.lighten helper result
     */
    async lighten(options: ColorLightenOptions): Promise<Color4>;
    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param options A `Color.lighten` request.
     *
     * @returns The Color.lighten helper result
     */
    async lighten(optionsOrAmount?: ColorLightenOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorLightenOptions = isColorLightenOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorLightenOptions);
        return (await this.api.lighten(options)).value;
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param color The input color.
     * @param other The second color.
     *
     * @returns The Color.mix helper result
     */
    async mix(color: Color4, other: Color4): Promise<Color4>;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param color The input color.
     * @param other The second color.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.mix helper result
     */
    async mix(color: Color4, other: Color4, space: string | null): Promise<Color4>;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param color The input color.
     * @param other The second color.
     * @param space The color space (default `rgb`).
     * @param weight The mixing weight (default `0.5`).
     *
     * @returns The Color.mix helper result
     */
    async mix(color: Color4, other: Color4, space: string | null, weight: number | null): Promise<Color4>;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param options A `Color.mix` request.
     *
     * @returns The Color.mix helper result
     */
    async mix(options: ColorMixOptions): Promise<Color4>;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param options A `Color.mix` request.
     *
     * @returns The Color.mix helper result
     */
    async mix(optionsOrColor?: ColorMixOptions | Color4, other?: Color4, space?: string | null, weight?: number | null): Promise<Color4> {
        const options: ColorMixOptions = isColorMixOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, other: other, space: space, weight: weight } as ColorMixOptions);
        return (await this.api.mix(options)).value;
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param color The input color.
     * @param delta The per-component delta.
     *
     * @returns The Color.offset helper result
     */
    async offset(color: Color4, delta: number[]): Promise<Color4>;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param color The input color.
     * @param delta The per-component delta.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.offset helper result
     */
    async offset(color: Color4, delta: number[], space: string | null): Promise<Color4>;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param options A `Color.offset` request.
     *
     * @returns The Color.offset helper result
     */
    async offset(options: ColorOffsetOptions): Promise<Color4>;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param options A `Color.offset` request.
     *
     * @returns The Color.offset helper result
     */
    async offset(optionsOrColor?: ColorOffsetOptions | Color4, delta?: number[], space?: string | null): Promise<Color4> {
        const options: ColorOffsetOptions = isColorOffsetOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, delta: delta, space: space } as ColorOffsetOptions);
        return (await this.api.offset(options)).value;
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param channel The color keyframe channel.
     * @param delta The per-component delta.
     *
     * @returns The Color.offsetChannel helper result
     */
    async offsetChannel(channel: Channel2d, delta: number[]): Promise<Channel2d>;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param channel The color keyframe channel.
     * @param delta The per-component delta.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.offsetChannel helper result
     */
    async offsetChannel(channel: Channel2d, delta: number[], space: string | null): Promise<Channel2d>;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param options A `Color.offsetChannel` request.
     *
     * @returns The Color.offsetChannel helper result
     */
    async offsetChannel(options: ColorOffsetChannelOptions): Promise<Channel2d>;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param options A `Color.offsetChannel` request.
     *
     * @returns The Color.offsetChannel helper result
     */
    async offsetChannel(optionsOrChannel?: ColorOffsetChannelOptions | Channel2d, delta?: number[], space?: string | null): Promise<Channel2d> {
        const options: ColorOffsetChannelOptions = isColorOffsetChannelOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, delta: delta, space: space } as ColorOffsetChannelOptions);
        return (await this.api.offsetChannel(options)).value;
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The Color.opacify helper result
     */
    async opacify(amount: number, color: Color4): Promise<Color4>;
    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param options A `Color.opacify` request.
     *
     * @returns The Color.opacify helper result
     */
    async opacify(options: ColorOpacifyOptions): Promise<Color4>;
    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param options A `Color.opacify` request.
     *
     * @returns The Color.opacify helper result
     */
    async opacify(optionsOrAmount?: ColorOpacifyOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorOpacifyOptions = isColorOpacifyOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorOpacifyOptions);
        return (await this.api.opacify(options)).value;
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     *
     * @returns The Color.randomize helper result
     */
    async randomize(color: Color4): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     *
     * @returns The Color.randomize helper result
     */
    async randomize(color: Color4, max: number[] | null): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     *
     * @returns The Color.randomize helper result
     */
    async randomize(color: Color4, max: number[] | null, min: number[] | null): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     *
     * @returns The Color.randomize helper result
     */
    async randomize(color: Color4, max: number[] | null, min: number[] | null, seed: number | null): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.randomize helper result
     */
    async randomize(color: Color4, max: number[] | null, min: number[] | null, seed: number | null, space: string | null): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param options A `Color.randomize` request.
     *
     * @returns The Color.randomize helper result
     */
    async randomize(options: ColorRandomizeOptions): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param options A `Color.randomize` request.
     *
     * @returns The Color.randomize helper result
     */
    async randomize(optionsOrColor?: ColorRandomizeOptions | Color4, max?: number[] | null, min?: number[] | null, seed?: number | null, space?: string | null): Promise<Color4> {
        const options: ColorRandomizeOptions = isColorRandomizeOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, max: max, min: min, seed: seed, space: space } as ColorRandomizeOptions);
        return (await this.api.randomize(options)).value;
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     *
     * @returns The Color.randomizeChannel helper result
     */
    async randomizeChannel(channel: Channel2d): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     *
     * @returns The Color.randomizeChannel helper result
     */
    async randomizeChannel(channel: Channel2d, max: number[] | null): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     *
     * @returns The Color.randomizeChannel helper result
     */
    async randomizeChannel(channel: Channel2d, max: number[] | null, min: number[] | null): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     *
     * @returns The Color.randomizeChannel helper result
     */
    async randomizeChannel(channel: Channel2d, max: number[] | null, min: number[] | null, seed: number | null): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.randomizeChannel helper result
     */
    async randomizeChannel(channel: Channel2d, max: number[] | null, min: number[] | null, seed: number | null, space: string | null): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param options A `Color.randomizeChannel` request.
     *
     * @returns The Color.randomizeChannel helper result
     */
    async randomizeChannel(options: ColorRandomizeChannelOptions): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param options A `Color.randomizeChannel` request.
     *
     * @returns The Color.randomizeChannel helper result
     */
    async randomizeChannel(optionsOrChannel?: ColorRandomizeChannelOptions | Channel2d, max?: number[] | null, min?: number[] | null, seed?: number | null, space?: string | null): Promise<Channel2d> {
        const options: ColorRandomizeChannelOptions = isColorRandomizeChannelOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, max: max, min: min, seed: seed, space: space } as ColorRandomizeChannelOptions);
        return (await this.api.randomizeChannel(options)).value;
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param color The input color.
     * @param degrees The hue rotation in degrees.
     *
     * @returns The Color.rotateHue helper result
     */
    async rotateHue(color: Color4, degrees: number): Promise<Color4>;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options A `Color.rotateHue` request.
     *
     * @returns The Color.rotateHue helper result
     */
    async rotateHue(options: ColorRotateHueOptions): Promise<Color4>;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options A `Color.rotateHue` request.
     *
     * @returns The Color.rotateHue helper result
     */
    async rotateHue(optionsOrColor?: ColorRotateHueOptions | Color4, degrees?: number): Promise<Color4> {
        const options: ColorRotateHueOptions = isColorRotateHueOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, degrees: degrees } as ColorRotateHueOptions);
        return (await this.api.rotateHue(options)).value;
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The Color.saturate helper result
     */
    async saturate(amount: number, color: Color4): Promise<Color4>;
    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param options A `Color.saturate` request.
     *
     * @returns The Color.saturate helper result
     */
    async saturate(options: ColorSaturateOptions): Promise<Color4>;
    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param options A `Color.saturate` request.
     *
     * @returns The Color.saturate helper result
     */
    async saturate(optionsOrAmount?: ColorSaturateOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorSaturateOptions = isColorSaturateOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorSaturateOptions);
        return (await this.api.saturate(options)).value;
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param color The input color.
     * @param factor The per-component factor.
     *
     * @returns The Color.scale helper result
     */
    async scale(color: Color4, factor: number[]): Promise<Color4>;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param color The input color.
     * @param factor The per-component factor.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.scale helper result
     */
    async scale(color: Color4, factor: number[], space: string | null): Promise<Color4>;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param options A `Color.scale` request.
     *
     * @returns The Color.scale helper result
     */
    async scale(options: ColorScaleOptions): Promise<Color4>;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param options A `Color.scale` request.
     *
     * @returns The Color.scale helper result
     */
    async scale(optionsOrColor?: ColorScaleOptions | Color4, factor?: number[], space?: string | null): Promise<Color4> {
        const options: ColorScaleOptions = isColorScaleOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, factor: factor, space: space } as ColorScaleOptions);
        return (await this.api.scale(options)).value;
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param channel The color keyframe channel.
     * @param factor The per-component factor.
     *
     * @returns The Color.scaleChannel helper result
     */
    async scaleChannel(channel: Channel2d, factor: number[]): Promise<Channel2d>;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param channel The color keyframe channel.
     * @param factor The per-component factor.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.scaleChannel helper result
     */
    async scaleChannel(channel: Channel2d, factor: number[], space: string | null): Promise<Channel2d>;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param options A `Color.scaleChannel` request.
     *
     * @returns The Color.scaleChannel helper result
     */
    async scaleChannel(options: ColorScaleChannelOptions): Promise<Channel2d>;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param options A `Color.scaleChannel` request.
     *
     * @returns The Color.scaleChannel helper result
     */
    async scaleChannel(optionsOrChannel?: ColorScaleChannelOptions | Channel2d, factor?: number[], space?: string | null): Promise<Channel2d> {
        const options: ColorScaleChannelOptions = isColorScaleChannelOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, factor: factor, space: space } as ColorScaleChannelOptions);
        return (await this.api.scaleChannel(options)).value;
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param color The input color.
     * @param component The component index.
     * @param value The new component value.
     *
     * @returns The Color.setComponent helper result
     */
    async setComponent(color: Color4, component: number, value: number): Promise<Color4>;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param color The input color.
     * @param component The component index.
     * @param value The new component value.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.setComponent helper result
     */
    async setComponent(color: Color4, component: number, value: number, space: string | null): Promise<Color4>;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param options A `Color.setComponent` request.
     *
     * @returns The Color.setComponent helper result
     */
    async setComponent(options: ColorSetComponentOptions): Promise<Color4>;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param options A `Color.setComponent` request.
     *
     * @returns The Color.setComponent helper result
     */
    async setComponent(optionsOrColor?: ColorSetComponentOptions | Color4, component?: number, value?: number, space?: string | null): Promise<Color4> {
        const options: ColorSetComponentOptions = isColorSetComponentOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, component: component, value: value, space: space } as ColorSetComponentOptions);
        return (await this.api.setComponent(options)).value;
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param color The input color.
     *
     * @returns The Color.shade helper result
     */
    async shade(color: Color4): Promise<Color4>;
    /**
     * Mix a color toward black by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.shade helper result
     */
    async shade(color: Color4, space: string | null): Promise<Color4>;
    /**
     * Mix a color toward black by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     * @param weight The shade weight (default `0.5`).
     *
     * @returns The Color.shade helper result
     */
    async shade(color: Color4, space: string | null, weight: number | null): Promise<Color4>;
    /**
     * Mix a color toward black by the given weight.
     *
     * @param options A `Color.shade` request.
     *
     * @returns The Color.shade helper result
     */
    async shade(options: ColorShadeOptions): Promise<Color4>;
    /**
     * Mix a color toward black by the given weight.
     *
     * @param options A `Color.shade` request.
     *
     * @returns The Color.shade helper result
     */
    async shade(optionsOrColor?: ColorShadeOptions | Color4, space?: string | null, weight?: number | null): Promise<Color4> {
        const options: ColorShadeOptions = isColorShadeOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, space: space, weight: weight } as ColorShadeOptions);
        return (await this.api.shade(options)).value;
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param color The input color.
     *
     * @returns The Color.tint helper result
     */
    async tint(color: Color4): Promise<Color4>;
    /**
     * Mix a color toward white by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.tint helper result
     */
    async tint(color: Color4, space: string | null): Promise<Color4>;
    /**
     * Mix a color toward white by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     * @param weight The tint weight (default `0.5`).
     *
     * @returns The Color.tint helper result
     */
    async tint(color: Color4, space: string | null, weight: number | null): Promise<Color4>;
    /**
     * Mix a color toward white by the given weight.
     *
     * @param options A `Color.tint` request.
     *
     * @returns The Color.tint helper result
     */
    async tint(options: ColorTintOptions): Promise<Color4>;
    /**
     * Mix a color toward white by the given weight.
     *
     * @param options A `Color.tint` request.
     *
     * @returns The Color.tint helper result
     */
    async tint(optionsOrColor?: ColorTintOptions | Color4, space?: string | null, weight?: number | null): Promise<Color4> {
        const options: ColorTintOptions = isColorTintOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, space: space, weight: weight } as ColorTintOptions);
        return (await this.api.tint(options)).value;
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param color The input color.
     *
     * @returns The Color.toSpace helper result
     */
    async toSpace(color: Color4): Promise<number[]>;
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     *
     * @returns The Color.toSpace helper result
     */
    async toSpace(color: Color4, space: string | null): Promise<number[]>;
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param options A `Color.toSpace` request.
     *
     * @returns The Color.toSpace helper result
     */
    async toSpace(options: ColorToSpaceOptions): Promise<number[]>;
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param options A `Color.toSpace` request.
     *
     * @returns The Color.toSpace helper result
     */
    async toSpace(optionsOrColor?: ColorToSpaceOptions | Color4, space?: string | null): Promise<number[]> {
        const options: ColorToSpaceOptions = isColorToSpaceOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, space: space } as ColorToSpaceOptions);
        return (await this.api.toSpace(options)).value;
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The Color.transparentize helper result
     */
    async transparentize(amount: number, color: Color4): Promise<Color4>;
    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param options A `Color.transparentize` request.
     *
     * @returns The Color.transparentize helper result
     */
    async transparentize(options: ColorTransparentizeOptions): Promise<Color4>;
    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param options A `Color.transparentize` request.
     *
     * @returns The Color.transparentize helper result
     */
    async transparentize(optionsOrAmount?: ColorTransparentizeOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorTransparentizeOptions = isColorTransparentizeOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorTransparentizeOptions);
        return (await this.api.transparentize(options)).value;
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param color The input color.
     *
     * @returns The Color.withAlpha helper result
     */
    async withAlpha(alpha: number, color: Color4): Promise<Color4>;
    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param options A `Color.withAlpha` request.
     *
     * @returns The Color.withAlpha helper result
     */
    async withAlpha(options: ColorWithAlphaOptions): Promise<Color4>;
    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param options A `Color.withAlpha` request.
     *
     * @returns The Color.withAlpha helper result
     */
    async withAlpha(optionsOrAlpha?: ColorWithAlphaOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorWithAlphaOptions = isColorWithAlphaOptions(optionsOrAlpha)
            ? optionsOrAlpha
            : ({ alpha: optionsOrAlpha, color: color } as ColorWithAlphaOptions);
        return (await this.api.withAlpha(options)).value;
    }
}
