import type { Configuration } from '../../../../runtime';
import { ColorAPI } from '../../../../api/color/ColorAPI';
import type { Channel2d } from '../../../../models/keyframe/Channel2d';
import type { Color4 } from '../../../../models/color/Color4';
import type { ColorApplyOp } from '../../../../models/color/ColorApplyOp';
import type { ColorSpace } from '../../../../models/color/ColorSpace';
import type { ColorStop } from '../../../../models/color/ColorStop';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { ColorAdjustHueOptions, ColorApplyChannelOptions, ColorApplyOptions, ColorComplementOptions, ColorDarkenOptions, ColorDesaturateOptions, ColorFadeInOptions, ColorFadeOptions, ColorFadeOutOptions, ColorFromSpaceOptions, ColorGradientChannelOptions, ColorGradientOptions, ColorGrayscaleOptions, ColorInvertOptions, ColorLightenOptions, ColorMixOptions, ColorOffsetChannelOptions, ColorOffsetOptions, ColorOpacifyOptions, ColorRandomizeChannelOptions, ColorRandomizeOptions, ColorRotateHueOptions, ColorSaturateOptions, ColorScaleChannelOptions, ColorScaleOptions, ColorSetComponentOptions, ColorShadeOptions, ColorTintOptions, ColorToSpaceOptions, ColorTransparentizeOptions, ColorWithAlphaOptions, HelperOptions } from '../../../options';
import { isColorAdjustHueOptions, isColorApplyChannelOptions, isColorApplyOptions, isColorComplementOptions, isColorDarkenOptions, isColorDesaturateOptions, isColorFadeInOptions, isColorFadeOptions, isColorFadeOutOptions, isColorFromSpaceOptions, isColorGradientChannelOptions, isColorGradientOptions, isColorGrayscaleOptions, isColorInvertOptions, isColorLightenOptions, isColorMixOptions, isColorOffsetChannelOptions, isColorOffsetOptions, isColorOpacifyOptions, isColorRandomizeChannelOptions, isColorRandomizeOptions, isColorRotateHueOptions, isColorSaturateOptions, isColorScaleChannelOptions, isColorScaleOptions, isColorSetComponentOptions, isColorShadeOptions, isColorTintOptions, isColorToSpaceOptions, isColorTransparentizeOptions, isColorWithAlphaOptions, isHelperOptions } from '../../../options';

/**
 * The stateless osbClient `Color` base client.
 */
export abstract class Color {
    /** The stateless native bridge configuration resolved by the `Color` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Color` must be bound to a stateless native bridge.');
    }

    /** The generated `Color` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Color` must be bound to a stateless native bridge.');
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param color The input color.
     * @param degrees The hue rotation in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static async adjustHue(color: Color4, degrees: number): Promise<Color4>;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static async adjustHue(options: ColorAdjustHueOptions): Promise<Color4>;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static async adjustHue(optionsOrColor?: ColorAdjustHueOptions | Color4, degrees?: number): Promise<Color4> {
        const options: ColorAdjustHueOptions = isColorAdjustHueOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, degrees: degrees } as ColorAdjustHueOptions);
        return (await new ColorAPI(this.configuration).adjustHue(options)).value;
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     *
     * @returns The color after applying the named operation
     */
    static async apply(color: Color4, op: ColorApplyOp): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     *
     * @returns The color after applying the named operation
     */
    static async apply(color: Color4, op: ColorApplyOp, alpha: number | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     *
     * @returns The color after applying the named operation
     */
    static async apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     *
     * @returns The color after applying the named operation
     */
    static async apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null): Promise<Color4>;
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
     * @returns The color after applying the named operation
     */
    static async apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The second color for `mix`.
     *
     * @returns The color after applying the named operation
     */
    static async apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The second color for `mix`.
     * @param space The color space.
     *
     * @returns The color after applying the named operation
     */
    static async apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The second color for `mix`.
     * @param space The color space.
     * @param value The numeric component operand for the color operation.
     *
     * @returns The color after applying the named operation
     */
    static async apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null, value: number | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The second color for `mix`.
     * @param space The color space.
     * @param value The numeric component operand for the color operation.
     * @param weight The mixing weight.
     *
     * @returns The color after applying the named operation
     */
    static async apply(color: Color4, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null, value: number | null, weight: number | null): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param options Apply a named color operation to a single color.
     *
     * @returns The color after applying the named operation
     */
    static async apply(options: ColorApplyOptions): Promise<Color4>;
    /**
     * Apply a named color operation to a single color.
     *
     * @param options Apply a named color operation to a single color.
     *
     * @returns The color after applying the named operation
     */
    static async apply(optionsOrColor?: ColorApplyOptions | Color4, op?: ColorApplyOp, alpha?: number | null, amount?: number | null, component?: number | null, degrees?: number | null, other?: Color4 | null, space?: ColorSpace | null, value?: number | null, weight?: number | null): Promise<Color4> {
        const options: ColorApplyOptions = isColorApplyOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, op: op, alpha: alpha, amount: amount, component: component, degrees: degrees, other: other, space: space, value: value, weight: weight } as ColorApplyOptions);
        return (await new ColorAPI(this.configuration).apply(options)).value;
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(channel: Channel2d, op: ColorApplyOp): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null): Promise<Channel2d>;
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
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The second color for `mix`.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The second color for `mix`.
     * @param space The color space.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The second color for `mix`.
     * @param space The color space.
     * @param value The numeric component operand applied to each channel keyframe.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null, value: number | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The second color for `mix`.
     * @param space The color space.
     * @param value The numeric component operand applied to each channel keyframe.
     * @param weight The mixing weight.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(channel: Channel2d, op: ColorApplyOp, alpha: number | null, amount: number | null, component: number | null, degrees: number | null, other: Color4 | null, space: ColorSpace | null, value: number | null, weight: number | null): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param options Apply a named color operation to every keyframe in a color channel.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(options: ColorApplyChannelOptions): Promise<Channel2d>;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param options Apply a named color operation to every keyframe in a color channel.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(optionsOrChannel?: ColorApplyChannelOptions | Channel2d, op?: ColorApplyOp, alpha?: number | null, amount?: number | null, component?: number | null, degrees?: number | null, other?: Color4 | null, space?: ColorSpace | null, value?: number | null, weight?: number | null): Promise<Channel2d> {
        const options: ColorApplyChannelOptions = isColorApplyChannelOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, op: op, alpha: alpha, amount: amount, component: component, degrees: degrees, other: other, space: space, value: value, weight: weight } as ColorApplyChannelOptions);
        return (await new ColorAPI(this.configuration).applyChannel(options)).value;
    }

    /**
     * Dispatch a raw color helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw color helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw color helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw color helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await new ColorAPI(this.configuration).call(options)).value;
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param color The input color.
     *
     * @returns The complementary color, 180 degrees around the hue wheel
     */
    static async complement(color: Color4): Promise<Color4>;
    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param options Return the color with its HSL hue rotated by 180 degrees.
     *
     * @returns The complementary color, 180 degrees around the hue wheel
     */
    static async complement(options: ColorComplementOptions): Promise<Color4>;
    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param options Return the color with its HSL hue rotated by 180 degrees.
     *
     * @returns The complementary color, 180 degrees around the hue wheel
     */
    static async complement(optionsOrColor?: ColorComplementOptions | Color4): Promise<Color4> {
        const options: ColorComplementOptions = isColorComplementOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor } as ColorComplementOptions);
        return (await new ColorAPI(this.configuration).complement(options)).value;
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The color with its HSL lightness reduced
     */
    static async darken(amount: number, color: Color4): Promise<Color4>;
    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param options Reduce a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness reduced
     */
    static async darken(options: ColorDarkenOptions): Promise<Color4>;
    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param options Reduce a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness reduced
     */
    static async darken(optionsOrAmount?: ColorDarkenOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorDarkenOptions = isColorDarkenOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorDarkenOptions);
        return (await new ColorAPI(this.configuration).darken(options)).value;
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The color with its HSL saturation reduced
     */
    static async desaturate(amount: number, color: Color4): Promise<Color4>;
    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param options Reduce a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation reduced
     */
    static async desaturate(options: ColorDesaturateOptions): Promise<Color4>;
    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param options Reduce a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation reduced
     */
    static async desaturate(optionsOrAmount?: ColorDesaturateOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorDesaturateOptions = isColorDesaturateOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorDesaturateOptions);
        return (await new ColorAPI(this.configuration).desaturate(options)).value;
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param color The input color.
     *
     * @returns The color with alpha set to the requested value
     */
    static async fade(alpha: number, color: Color4): Promise<Color4>;
    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param options Set a color's alpha channel to the given alpha value.
     *
     * @returns The color with alpha set to the requested value
     */
    static async fade(options: ColorFadeOptions): Promise<Color4>;
    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param options Set a color's alpha channel to the given alpha value.
     *
     * @returns The color with alpha set to the requested value
     */
    static async fade(optionsOrAlpha?: ColorFadeOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorFadeOptions = isColorFadeOptions(optionsOrAlpha)
            ? optionsOrAlpha
            : ({ alpha: optionsOrAlpha, color: color } as ColorFadeOptions);
        return (await new ColorAPI(this.configuration).fade(options)).value;
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The color with raised alpha
     */
    static async fadeIn(amount: number, color: Color4): Promise<Color4>;
    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param options Raise a color's alpha channel by the given amount.
     *
     * @returns The color with raised alpha
     */
    static async fadeIn(options: ColorFadeInOptions): Promise<Color4>;
    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param options Raise a color's alpha channel by the given amount.
     *
     * @returns The color with raised alpha
     */
    static async fadeIn(optionsOrAmount?: ColorFadeInOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorFadeInOptions = isColorFadeInOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorFadeInOptions);
        return (await new ColorAPI(this.configuration).fadeIn(options)).value;
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The color with lowered alpha
     */
    static async fadeOut(amount: number, color: Color4): Promise<Color4>;
    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param options Lower a color's alpha channel by the given amount.
     *
     * @returns The color with lowered alpha
     */
    static async fadeOut(options: ColorFadeOutOptions): Promise<Color4>;
    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param options Lower a color's alpha channel by the given amount.
     *
     * @returns The color with lowered alpha
     */
    static async fadeOut(optionsOrAmount?: ColorFadeOutOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorFadeOutOptions = isColorFadeOutOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorFadeOutOptions);
        return (await new ColorAPI(this.configuration).fadeOut(options)).value;
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param value The color components in the source space.
     *
     * @returns The color converted from the requested color space
     */
    static async fromSpace(value: Vector4): Promise<Color4>;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param value The color components in the source space.
     * @param space The color space (default `rgb`).
     *
     * @returns The color converted from the requested color space
     */
    static async fromSpace(value: Vector4, space: ColorSpace | null): Promise<Color4>;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param options Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @returns The color converted from the requested color space
     */
    static async fromSpace(options: ColorFromSpaceOptions): Promise<Color4>;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param options Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @returns The color converted from the requested color space
     */
    static async fromSpace(optionsOrValue?: ColorFromSpaceOptions | Vector4, space?: ColorSpace | null): Promise<Color4> {
        const options: ColorFromSpaceOptions = isColorFromSpaceOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue, space: space } as ColorFromSpaceOptions);
        return (await new ColorAPI(this.configuration).fromSpace(options)).value;
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static async gradient(stops: ColorStop[], t: number): Promise<Color4>;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     * @param repeat Whether the gradient repeats.
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static async gradient(stops: ColorStop[], t: number, repeat: boolean | null): Promise<Color4>;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     * @param repeat Whether the gradient repeats.
     * @param space The color space (default `rgb`).
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static async gradient(stops: ColorStop[], t: number, repeat: boolean | null, space: ColorSpace | null): Promise<Color4>;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param options Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static async gradient(options: ColorGradientOptions): Promise<Color4>;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param options Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static async gradient(optionsOrStops?: ColorGradientOptions | ColorStop[], t?: number, repeat?: boolean | null, space?: ColorSpace | null): Promise<Color4> {
        const options: ColorGradientOptions = isColorGradientOptions(optionsOrStops)
            ? optionsOrStops
            : ({ stops: optionsOrStops, t: t, repeat: repeat, space: space } as ColorGradientOptions);
        return (await new ColorAPI(this.configuration).gradient(options)).value;
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static async gradientChannel(stops: ColorStop[]): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static async gradientChannel(stops: ColorStop[], count: number | null): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     * @param end The range end.
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static async gradientChannel(stops: ColorStop[], count: number | null, end: number | null): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     * @param end The range end.
     * @param repeat Whether the gradient repeats.
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static async gradientChannel(stops: ColorStop[], count: number | null, end: number | null, repeat: boolean | null): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     * @param end The range end.
     * @param repeat Whether the gradient repeats.
     * @param space The color space (default `rgb`).
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static async gradientChannel(stops: ColorStop[], count: number | null, end: number | null, repeat: boolean | null, space: ColorSpace | null): Promise<Channel2d>;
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
     * @returns The color channel sampled from the gradient over the requested range
     */
    static async gradientChannel(stops: ColorStop[], count: number | null, end: number | null, repeat: boolean | null, space: ColorSpace | null, start: number | null): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param options Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static async gradientChannel(options: ColorGradientChannelOptions): Promise<Channel2d>;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param options Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static async gradientChannel(optionsOrStops?: ColorGradientChannelOptions | ColorStop[], count?: number | null, end?: number | null, repeat?: boolean | null, space?: ColorSpace | null, start?: number | null): Promise<Channel2d> {
        const options: ColorGradientChannelOptions = isColorGradientChannelOptions(optionsOrStops)
            ? optionsOrStops
            : ({ stops: optionsOrStops, count: count, end: end, repeat: repeat, space: space, start: start } as ColorGradientChannelOptions);
        return (await new ColorAPI(this.configuration).gradientChannel(options)).value;
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param color The input color.
     *
     * @returns The color with HSL saturation removed
     */
    static async grayscale(color: Color4): Promise<Color4>;
    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param options Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @returns The color with HSL saturation removed
     */
    static async grayscale(options: ColorGrayscaleOptions): Promise<Color4>;
    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param options Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @returns The color with HSL saturation removed
     */
    static async grayscale(optionsOrColor?: ColorGrayscaleOptions | Color4): Promise<Color4> {
        const options: ColorGrayscaleOptions = isColorGrayscaleOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor } as ColorGrayscaleOptions);
        return (await new ColorAPI(this.configuration).grayscale(options)).value;
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param color The input color.
     *
     * @returns The color with RGB channels inverted
     */
    static async invert(color: Color4): Promise<Color4>;
    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param options Invert RGB channels while keeping alpha unchanged.
     *
     * @returns The color with RGB channels inverted
     */
    static async invert(options: ColorInvertOptions): Promise<Color4>;
    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param options Invert RGB channels while keeping alpha unchanged.
     *
     * @returns The color with RGB channels inverted
     */
    static async invert(optionsOrColor?: ColorInvertOptions | Color4): Promise<Color4> {
        const options: ColorInvertOptions = isColorInvertOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor } as ColorInvertOptions);
        return (await new ColorAPI(this.configuration).invert(options)).value;
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The color with its HSL lightness raised
     */
    static async lighten(amount: number, color: Color4): Promise<Color4>;
    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param options Raise a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness raised
     */
    static async lighten(options: ColorLightenOptions): Promise<Color4>;
    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param options Raise a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness raised
     */
    static async lighten(optionsOrAmount?: ColorLightenOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorLightenOptions = isColorLightenOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorLightenOptions);
        return (await new ColorAPI(this.configuration).lighten(options)).value;
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param color The input color.
     * @param other The second color.
     *
     * @returns The blended color
     */
    static async mix(color: Color4, other: Color4): Promise<Color4>;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param color The input color.
     * @param other The second color.
     * @param space The color space (default `rgb`).
     *
     * @returns The blended color
     */
    static async mix(color: Color4, other: Color4, space: ColorSpace | null): Promise<Color4>;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param color The input color.
     * @param other The second color.
     * @param space The color space (default `rgb`).
     * @param weight The mixing weight (default `0.5`).
     *
     * @returns The blended color
     */
    static async mix(color: Color4, other: Color4, space: ColorSpace | null, weight: number | null): Promise<Color4>;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param options Blend two colors using a weighted mix that accounts for alpha.
     *
     * @returns The blended color
     */
    static async mix(options: ColorMixOptions): Promise<Color4>;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param options Blend two colors using a weighted mix that accounts for alpha.
     *
     * @returns The blended color
     */
    static async mix(optionsOrColor?: ColorMixOptions | Color4, other?: Color4, space?: ColorSpace | null, weight?: number | null): Promise<Color4> {
        const options: ColorMixOptions = isColorMixOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, other: other, space: space, weight: weight } as ColorMixOptions);
        return (await new ColorAPI(this.configuration).mix(options)).value;
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param color The input color.
     * @param delta The per-component delta.
     *
     * @returns The color with the component delta applied
     */
    static async offset(color: Color4, delta: Vector4): Promise<Color4>;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param color The input color.
     * @param delta The per-component delta.
     * @param space The color space (default `rgb`).
     *
     * @returns The color with the component delta applied
     */
    static async offset(color: Color4, delta: Vector4, space: ColorSpace | null): Promise<Color4>;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param options Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @returns The color with the component delta applied
     */
    static async offset(options: ColorOffsetOptions): Promise<Color4>;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param options Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @returns The color with the component delta applied
     */
    static async offset(optionsOrColor?: ColorOffsetOptions | Color4, delta?: Vector4, space?: ColorSpace | null): Promise<Color4> {
        const options: ColorOffsetOptions = isColorOffsetOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, delta: delta, space: space } as ColorOffsetOptions);
        return (await new ColorAPI(this.configuration).offset(options)).value;
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param channel The color keyframe channel.
     * @param delta The per-component delta.
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static async offsetChannel(channel: Channel2d, delta: Vector4): Promise<Channel2d>;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param channel The color keyframe channel.
     * @param delta The per-component delta.
     * @param space The color space (default `rgb`).
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static async offsetChannel(channel: Channel2d, delta: Vector4, space: ColorSpace | null): Promise<Channel2d>;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param options Offset every keyframe in a color channel by a per-component delta.
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static async offsetChannel(options: ColorOffsetChannelOptions): Promise<Channel2d>;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param options Offset every keyframe in a color channel by a per-component delta.
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static async offsetChannel(optionsOrChannel?: ColorOffsetChannelOptions | Channel2d, delta?: Vector4, space?: ColorSpace | null): Promise<Channel2d> {
        const options: ColorOffsetChannelOptions = isColorOffsetChannelOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, delta: delta, space: space } as ColorOffsetChannelOptions);
        return (await new ColorAPI(this.configuration).offsetChannel(options)).value;
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The color with increased alpha
     */
    static async opacify(amount: number, color: Color4): Promise<Color4>;
    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param options Increase a color's alpha channel by the given amount.
     *
     * @returns The color with increased alpha
     */
    static async opacify(options: ColorOpacifyOptions): Promise<Color4>;
    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param options Increase a color's alpha channel by the given amount.
     *
     * @returns The color with increased alpha
     */
    static async opacify(optionsOrAmount?: ColorOpacifyOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorOpacifyOptions = isColorOpacifyOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorOpacifyOptions);
        return (await new ColorAPI(this.configuration).opacify(options)).value;
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     *
     * @returns The color with seeded jitter applied
     */
    static async randomize(color: Color4): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     *
     * @returns The color with seeded jitter applied
     */
    static async randomize(color: Color4, max: Vector4 | null): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     *
     * @returns The color with seeded jitter applied
     */
    static async randomize(color: Color4, max: Vector4 | null, min: Vector4 | null): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     *
     * @returns The color with seeded jitter applied
     */
    static async randomize(color: Color4, max: Vector4 | null, min: Vector4 | null, seed: number | null): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     * @param space The color space (default `rgb`).
     *
     * @returns The color with seeded jitter applied
     */
    static async randomize(color: Color4, max: Vector4 | null, min: Vector4 | null, seed: number | null, space: ColorSpace | null): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param options Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @returns The color with seeded jitter applied
     */
    static async randomize(options: ColorRandomizeOptions): Promise<Color4>;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param options Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @returns The color with seeded jitter applied
     */
    static async randomize(optionsOrColor?: ColorRandomizeOptions | Color4, max?: Vector4 | null, min?: Vector4 | null, seed?: number | null, space?: ColorSpace | null): Promise<Color4> {
        const options: ColorRandomizeOptions = isColorRandomizeOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, max: max, min: min, seed: seed, space: space } as ColorRandomizeOptions);
        return (await new ColorAPI(this.configuration).randomize(options)).value;
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static async randomizeChannel(channel: Channel2d): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static async randomizeChannel(channel: Channel2d, max: Vector4 | null): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static async randomizeChannel(channel: Channel2d, max: Vector4 | null, min: Vector4 | null): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static async randomizeChannel(channel: Channel2d, max: Vector4 | null, min: Vector4 | null, seed: number | null): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     * @param space The color space (default `rgb`).
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static async randomizeChannel(channel: Channel2d, max: Vector4 | null, min: Vector4 | null, seed: number | null, space: ColorSpace | null): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param options Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static async randomizeChannel(options: ColorRandomizeChannelOptions): Promise<Channel2d>;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param options Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static async randomizeChannel(optionsOrChannel?: ColorRandomizeChannelOptions | Channel2d, max?: Vector4 | null, min?: Vector4 | null, seed?: number | null, space?: ColorSpace | null): Promise<Channel2d> {
        const options: ColorRandomizeChannelOptions = isColorRandomizeChannelOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, max: max, min: min, seed: seed, space: space } as ColorRandomizeChannelOptions);
        return (await new ColorAPI(this.configuration).randomizeChannel(options)).value;
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param color The input color.
     * @param degrees The hue rotation in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static async rotateHue(color: Color4, degrees: number): Promise<Color4>;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static async rotateHue(options: ColorRotateHueOptions): Promise<Color4>;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static async rotateHue(optionsOrColor?: ColorRotateHueOptions | Color4, degrees?: number): Promise<Color4> {
        const options: ColorRotateHueOptions = isColorRotateHueOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, degrees: degrees } as ColorRotateHueOptions);
        return (await new ColorAPI(this.configuration).rotateHue(options)).value;
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The color with its HSL saturation raised
     */
    static async saturate(amount: number, color: Color4): Promise<Color4>;
    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param options Raise a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation raised
     */
    static async saturate(options: ColorSaturateOptions): Promise<Color4>;
    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param options Raise a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation raised
     */
    static async saturate(optionsOrAmount?: ColorSaturateOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorSaturateOptions = isColorSaturateOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorSaturateOptions);
        return (await new ColorAPI(this.configuration).saturate(options)).value;
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param color The input color.
     * @param factor The per-component factor.
     *
     * @returns The color with the component factors applied
     */
    static async scale(color: Color4, factor: Vector4): Promise<Color4>;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param color The input color.
     * @param factor The per-component factor.
     * @param space The color space (default `rgb`).
     *
     * @returns The color with the component factors applied
     */
    static async scale(color: Color4, factor: Vector4, space: ColorSpace | null): Promise<Color4>;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param options Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @returns The color with the component factors applied
     */
    static async scale(options: ColorScaleOptions): Promise<Color4>;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param options Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @returns The color with the component factors applied
     */
    static async scale(optionsOrColor?: ColorScaleOptions | Color4, factor?: Vector4, space?: ColorSpace | null): Promise<Color4> {
        const options: ColorScaleOptions = isColorScaleOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, factor: factor, space: space } as ColorScaleOptions);
        return (await new ColorAPI(this.configuration).scale(options)).value;
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param channel The color keyframe channel.
     * @param factor The per-component factor.
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static async scaleChannel(channel: Channel2d, factor: Vector4): Promise<Channel2d>;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param channel The color keyframe channel.
     * @param factor The per-component factor.
     * @param space The color space (default `rgb`).
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static async scaleChannel(channel: Channel2d, factor: Vector4, space: ColorSpace | null): Promise<Channel2d>;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param options Multiply every keyframe of a color channel by a per-component factor.
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static async scaleChannel(options: ColorScaleChannelOptions): Promise<Channel2d>;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param options Multiply every keyframe of a color channel by a per-component factor.
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static async scaleChannel(optionsOrChannel?: ColorScaleChannelOptions | Channel2d, factor?: Vector4, space?: ColorSpace | null): Promise<Channel2d> {
        const options: ColorScaleChannelOptions = isColorScaleChannelOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, factor: factor, space: space } as ColorScaleChannelOptions);
        return (await new ColorAPI(this.configuration).scaleChannel(options)).value;
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param color The input color.
     * @param component The component index.
     * @param value The new component value.
     *
     * @returns The color with the selected component replaced
     */
    static async setComponent(color: Color4, component: number, value: number): Promise<Color4>;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param color The input color.
     * @param component The component index.
     * @param value The new component value.
     * @param space The color space (default `rgb`).
     *
     * @returns The color with the selected component replaced
     */
    static async setComponent(color: Color4, component: number, value: number, space: ColorSpace | null): Promise<Color4>;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param options Replace one component of a color in the chosen color space.
     *
     * @returns The color with the selected component replaced
     */
    static async setComponent(options: ColorSetComponentOptions): Promise<Color4>;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param options Replace one component of a color in the chosen color space.
     *
     * @returns The color with the selected component replaced
     */
    static async setComponent(optionsOrColor?: ColorSetComponentOptions | Color4, component?: number, value?: number, space?: ColorSpace | null): Promise<Color4> {
        const options: ColorSetComponentOptions = isColorSetComponentOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, component: component, value: value, space: space } as ColorSetComponentOptions);
        return (await new ColorAPI(this.configuration).setComponent(options)).value;
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param color The input color.
     *
     * @returns The color mixed toward black
     */
    static async shade(color: Color4): Promise<Color4>;
    /**
     * Mix a color toward black by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     *
     * @returns The color mixed toward black
     */
    static async shade(color: Color4, space: ColorSpace | null): Promise<Color4>;
    /**
     * Mix a color toward black by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     * @param weight The shade weight (default `0.5`).
     *
     * @returns The color mixed toward black
     */
    static async shade(color: Color4, space: ColorSpace | null, weight: number | null): Promise<Color4>;
    /**
     * Mix a color toward black by the given weight.
     *
     * @param options Mix a color toward black by the given weight.
     *
     * @returns The color mixed toward black
     */
    static async shade(options: ColorShadeOptions): Promise<Color4>;
    /**
     * Mix a color toward black by the given weight.
     *
     * @param options Mix a color toward black by the given weight.
     *
     * @returns The color mixed toward black
     */
    static async shade(optionsOrColor?: ColorShadeOptions | Color4, space?: ColorSpace | null, weight?: number | null): Promise<Color4> {
        const options: ColorShadeOptions = isColorShadeOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, space: space, weight: weight } as ColorShadeOptions);
        return (await new ColorAPI(this.configuration).shade(options)).value;
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param color The input color.
     *
     * @returns The color mixed toward white
     */
    static async tint(color: Color4): Promise<Color4>;
    /**
     * Mix a color toward white by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     *
     * @returns The color mixed toward white
     */
    static async tint(color: Color4, space: ColorSpace | null): Promise<Color4>;
    /**
     * Mix a color toward white by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     * @param weight The tint weight (default `0.5`).
     *
     * @returns The color mixed toward white
     */
    static async tint(color: Color4, space: ColorSpace | null, weight: number | null): Promise<Color4>;
    /**
     * Mix a color toward white by the given weight.
     *
     * @param options Mix a color toward white by the given weight.
     *
     * @returns The color mixed toward white
     */
    static async tint(options: ColorTintOptions): Promise<Color4>;
    /**
     * Mix a color toward white by the given weight.
     *
     * @param options Mix a color toward white by the given weight.
     *
     * @returns The color mixed toward white
     */
    static async tint(optionsOrColor?: ColorTintOptions | Color4, space?: ColorSpace | null, weight?: number | null): Promise<Color4> {
        const options: ColorTintOptions = isColorTintOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, space: space, weight: weight } as ColorTintOptions);
        return (await new ColorAPI(this.configuration).tint(options)).value;
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param color The input color.
     *
     * @returns The color components in the requested color space
     */
    static async toSpace(color: Color4): Promise<number[]>;
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     *
     * @returns The color components in the requested color space
     */
    static async toSpace(color: Color4, space: ColorSpace | null): Promise<number[]>;
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param options Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @returns The color components in the requested color space
     */
    static async toSpace(options: ColorToSpaceOptions): Promise<number[]>;
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param options Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @returns The color components in the requested color space
     */
    static async toSpace(optionsOrColor?: ColorToSpaceOptions | Color4, space?: ColorSpace | null): Promise<number[]> {
        const options: ColorToSpaceOptions = isColorToSpaceOptions(optionsOrColor)
            ? optionsOrColor
            : ({ color: optionsOrColor, space: space } as ColorToSpaceOptions);
        return (await new ColorAPI(this.configuration).toSpace(options)).value;
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @returns The color with decreased alpha
     */
    static async transparentize(amount: number, color: Color4): Promise<Color4>;
    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param options Decrease a color's alpha channel by the given amount.
     *
     * @returns The color with decreased alpha
     */
    static async transparentize(options: ColorTransparentizeOptions): Promise<Color4>;
    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param options Decrease a color's alpha channel by the given amount.
     *
     * @returns The color with decreased alpha
     */
    static async transparentize(optionsOrAmount?: ColorTransparentizeOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorTransparentizeOptions = isColorTransparentizeOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, color: color } as ColorTransparentizeOptions);
        return (await new ColorAPI(this.configuration).transparentize(options)).value;
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param color The input color.
     *
     * @returns The color with alpha set to the requested value
     */
    static async withAlpha(alpha: number, color: Color4): Promise<Color4>;
    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param options Return a color with its alpha channel set to the given value.
     *
     * @returns The color with alpha set to the requested value
     */
    static async withAlpha(options: ColorWithAlphaOptions): Promise<Color4>;
    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param options Return a color with its alpha channel set to the given value.
     *
     * @returns The color with alpha set to the requested value
     */
    static async withAlpha(optionsOrAlpha?: ColorWithAlphaOptions | number, color?: Color4): Promise<Color4> {
        const options: ColorWithAlphaOptions = isColorWithAlphaOptions(optionsOrAlpha)
            ? optionsOrAlpha
            : ({ alpha: optionsOrAlpha, color: color } as ColorWithAlphaOptions);
        return (await new ColorAPI(this.configuration).withAlpha(options)).value;
    }
}
