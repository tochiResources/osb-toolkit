import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { ColorAPI } from '../../../api/color/ColorAPI';
import type { Channel2d } from '../../../models/keyframe/Channel2d';
import type { Color4 } from '../../../models/color/Color4';
import type { ColorApplyOp } from '../../../models/color/ColorApplyOp';
import type { ColorName } from '../../../models/color/ColorName';
import type { ColorStop } from '../../../models/color/ColorStop';
import type { RgbaColor } from '../../../models/color/RgbaColor';
import type { Vector4 } from '../../../models/core/Vector4';
import type { ColorAdjustHueOptions, ColorApplyChannelOptions, ColorApplyOptions, ColorComplementOptions, ColorDarkenOptions, ColorDesaturateOptions, ColorFadeInOptions, ColorFadeOptions, ColorFadeOutOptions, ColorFromHsbOptions, ColorFromHslOptions, ColorFromSpaceOptions, ColorGradientChannelOptions, ColorGradientOptions, ColorGrayscaleOptions, ColorInvertOptions, ColorLerpOptions, ColorLightenOptions, ColorMixOptions, ColorMultiplyRgbOptions, ColorNamedOptions, ColorOffsetChannelOptions, ColorOffsetOptions, ColorOpacifyOptions, ColorRandomizeChannelOptions, ColorRandomizeOptions, ColorRotateHueOptions, ColorSaturateOptions, ColorScaleChannelOptions, ColorScaleOptions, ColorSetComponentOptions, ColorShadeOptions, ColorTintOptions, ColorToHslOptions, ColorToRgba8Options, ColorToSpaceOptions, ColorTransparentizeOptions, ColorWithAlphaOptions, HelperOptions } from '../../options';
import { isColorAdjustHueOptions, isColorApplyChannelOptions, isColorApplyOptions, isColorComplementOptions, isColorDarkenOptions, isColorDesaturateOptions, isColorFadeInOptions, isColorFadeOptions, isColorFadeOutOptions, isColorFromHsbOptions, isColorFromHslOptions, isColorFromSpaceOptions, isColorGradientChannelOptions, isColorGradientOptions, isColorGrayscaleOptions, isColorInvertOptions, isColorLerpOptions, isColorLightenOptions, isColorMixOptions, isColorMultiplyRgbOptions, isColorNamedOptions, isColorOffsetChannelOptions, isColorOffsetOptions, isColorOpacifyOptions, isColorRandomizeChannelOptions, isColorRandomizeOptions, isColorRotateHueOptions, isColorSaturateOptions, isColorScaleChannelOptions, isColorScaleOptions, isColorSetComponentOptions, isColorShadeOptions, isColorTintOptions, isColorToHslOptions, isColorToRgba8Options, isColorToSpaceOptions, isColorTransparentizeOptions, isColorWithAlphaOptions, isHelperOptions } from '../../options';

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
    static adjustHue(color: Color4, degrees: number): Color4;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static adjustHue(options: ColorAdjustHueOptions): Color4;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static adjustHue(...args: unknown[]): Color4 {
        const options: ColorAdjustHueOptions =
            args.length === 1 && isColorAdjustHueOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], degrees: args[1] } as ColorAdjustHueOptions)
            : (() => {
                  throw new TypeError(`adjustHue: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).adjustHue(options)).value;
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     *
     * @returns The color after applying the named operation
     */
    static apply(color: Color4, op: ColorApplyOp): Color4;
    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param options The remaining options (`alpha`, `amount`, `component`, `degrees`, `other`, `space`, `value`, `weight`).
     *
     * @returns The color after applying the named operation
     */
    static apply(color: Color4, op: ColorApplyOp, options?: Omit<ColorApplyOptions, 'color' | 'op'>): Color4;
    /**
     * Apply a named color operation to a single color.
     *
     * @param options Apply a named color operation to a single color.
     *
     * @returns The color after applying the named operation
     */
    static apply(options: ColorApplyOptions): Color4;
    /**
     * Apply a named color operation to a single color.
     *
     * @param options Apply a named color operation to a single color.
     *
     * @returns The color after applying the named operation
     */
    static apply(...args: unknown[]): Color4 {
        const options: ColorApplyOptions =
            args.length === 1 && isColorApplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], op: args[1] } as ColorApplyOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), color: args[0], op: args[1] } as ColorApplyOptions)
            : (() => {
                  throw new TypeError(`apply: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).apply(options)).value;
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static applyChannel(channel: Channel2d, op: ColorApplyOp): Channel2d;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param options The remaining options (`alpha`, `amount`, `component`, `degrees`, `other`, `space`, `value`, `weight`).
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static applyChannel(channel: Channel2d, op: ColorApplyOp, options?: Omit<ColorApplyChannelOptions, 'channel' | 'op'>): Channel2d;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param options Apply a named color operation to every keyframe in a color channel.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static applyChannel(options: ColorApplyChannelOptions): Channel2d;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param options Apply a named color operation to every keyframe in a color channel.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static applyChannel(...args: unknown[]): Channel2d {
        const options: ColorApplyChannelOptions =
            args.length === 1 && isColorApplyChannelOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ channel: args[0], op: args[1] } as ColorApplyChannelOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), channel: args[0], op: args[1] } as ColorApplyChannelOptions)
            : (() => {
                  throw new TypeError(`applyChannel: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).applyChannel(options)).value;
    }

    /**
     * Dispatch a raw color helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static call(name: string): unknown;
    /**
     * Dispatch a raw color helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static call(name: string, input: unknown): unknown;
    /**
     * Dispatch a raw color helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static call(options: HelperOptions): unknown;
    /**
     * Dispatch a raw color helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static call(...args: unknown[]): unknown {
        const options: HelperOptions =
            args.length === 1 && isHelperOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as HelperOptions)
            : args.length === 2
            ? ({ name: args[0], input: args[1] } as HelperOptions)
            : (() => {
                  throw new TypeError(`call: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).call(options)).value;
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param color The input color.
     *
     * @returns The complementary color, 180 degrees around the hue wheel
     */
    static complement(color: Color4): Color4;
    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param options Return the color with its HSL hue rotated by 180 degrees.
     *
     * @returns The complementary color, 180 degrees around the hue wheel
     */
    static complement(options: ColorComplementOptions): Color4;
    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param options Return the color with its HSL hue rotated by 180 degrees.
     *
     * @returns The complementary color, 180 degrees around the hue wheel
     */
    static complement(...args: unknown[]): Color4 {
        const options: ColorComplementOptions =
            args.length === 1 && isColorComplementOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorComplementOptions)
            : (() => {
                  throw new TypeError(`complement: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).complement(options)).value;
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL lightness reduced
     */
    static darken(color: Color4, amount: number): Color4;
    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param options Reduce a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness reduced
     */
    static darken(options: ColorDarkenOptions): Color4;
    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param options Reduce a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness reduced
     */
    static darken(...args: unknown[]): Color4 {
        const options: ColorDarkenOptions =
            args.length === 1 && isColorDarkenOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorDarkenOptions)
            : (() => {
                  throw new TypeError(`darken: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).darken(options)).value;
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL saturation reduced
     */
    static desaturate(color: Color4, amount: number): Color4;
    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param options Reduce a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation reduced
     */
    static desaturate(options: ColorDesaturateOptions): Color4;
    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param options Reduce a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation reduced
     */
    static desaturate(...args: unknown[]): Color4 {
        const options: ColorDesaturateOptions =
            args.length === 1 && isColorDesaturateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorDesaturateOptions)
            : (() => {
                  throw new TypeError(`desaturate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).desaturate(options)).value;
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param color The input color.
     * @param alpha The target alpha.
     *
     * @returns The color with alpha set to the requested value
     */
    static fade(color: Color4, alpha: number): Color4;
    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param options Set a color's alpha channel to the given alpha value.
     *
     * @returns The color with alpha set to the requested value
     */
    static fade(options: ColorFadeOptions): Color4;
    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param options Set a color's alpha channel to the given alpha value.
     *
     * @returns The color with alpha set to the requested value
     */
    static fade(...args: unknown[]): Color4 {
        const options: ColorFadeOptions =
            args.length === 1 && isColorFadeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], alpha: args[1] } as ColorFadeOptions)
            : (() => {
                  throw new TypeError(`fade: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).fade(options)).value;
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with raised alpha
     */
    static fadeIn(color: Color4, amount: number): Color4;
    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param options Raise a color's alpha channel by the given amount.
     *
     * @returns The color with raised alpha
     */
    static fadeIn(options: ColorFadeInOptions): Color4;
    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param options Raise a color's alpha channel by the given amount.
     *
     * @returns The color with raised alpha
     */
    static fadeIn(...args: unknown[]): Color4 {
        const options: ColorFadeInOptions =
            args.length === 1 && isColorFadeInOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorFadeInOptions)
            : (() => {
                  throw new TypeError(`fadeIn: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).fadeIn(options)).value;
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with lowered alpha
     */
    static fadeOut(color: Color4, amount: number): Color4;
    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param options Lower a color's alpha channel by the given amount.
     *
     * @returns The color with lowered alpha
     */
    static fadeOut(options: ColorFadeOutOptions): Color4;
    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param options Lower a color's alpha channel by the given amount.
     *
     * @returns The color with lowered alpha
     */
    static fadeOut(...args: unknown[]): Color4 {
        const options: ColorFadeOutOptions =
            args.length === 1 && isColorFadeOutOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorFadeOutOptions)
            : (() => {
                  throw new TypeError(`fadeOut: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).fadeOut(options)).value;
    }

    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * @param hue The hue in turns.
     * @param saturation The saturation.
     * @param brightness The brightness.
     * @param alpha The alpha.
     *
     * @returns Build a color from hue/saturation/brightness/alpha components.
     */
    static fromHsb(hue: number, saturation: number, brightness: number, alpha: number): Color4;
    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * @param options Build a color from hue/saturation/brightness/alpha components.
     *
     * @returns Build a color from hue/saturation/brightness/alpha components.
     */
    static fromHsb(options: ColorFromHsbOptions): Color4;
    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * @param options Build a color from hue/saturation/brightness/alpha components.
     *
     * @returns Build a color from hue/saturation/brightness/alpha components.
     */
    static fromHsb(...args: unknown[]): Color4 {
        const options: ColorFromHsbOptions =
            args.length === 1 && isColorFromHsbOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ hue: args[0], saturation: args[1], brightness: args[2], alpha: args[3] } as ColorFromHsbOptions)
            : (() => {
                  throw new TypeError(`fromHsb: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).fromHsb(options)).value;
    }

    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @param hsl The hue/saturation/lightness/alpha vector.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static fromHsl(hsl: Vector4): Color4;
    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @param options Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static fromHsl(options: ColorFromHslOptions): Color4;
    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @param options Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static fromHsl(...args: unknown[]): Color4 {
        const options: ColorFromHslOptions =
            args.length === 1 && isColorFromHslOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ hsl: args[0] } as ColorFromHslOptions)
            : (() => {
                  throw new TypeError(`fromHsl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).fromHsl(options)).value;
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param value The color components in the source space.
     *
     * @returns The color converted from the requested color space
     */
    static fromSpace(value: Vector4): Color4;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param value The color components in the source space.
     * @param options The remaining options (`space`).
     *
     * @returns The color converted from the requested color space
     */
    static fromSpace(value: Vector4, options?: Omit<ColorFromSpaceOptions, 'value'>): Color4;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param options Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @returns The color converted from the requested color space
     */
    static fromSpace(options: ColorFromSpaceOptions): Color4;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param options Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @returns The color converted from the requested color space
     */
    static fromSpace(...args: unknown[]): Color4 {
        const options: ColorFromSpaceOptions =
            args.length === 1 && isColorFromSpaceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as ColorFromSpaceOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), value: args[0] } as ColorFromSpaceOptions)
            : (() => {
                  throw new TypeError(`fromSpace: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).fromSpace(options)).value;
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static gradient(stops: ColorStop[], t: number): Color4;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     * @param options The remaining options (`repeat`, `space`).
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static gradient(stops: ColorStop[], t: number, options?: Omit<ColorGradientOptions, 'stops' | 't'>): Color4;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param options Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static gradient(options: ColorGradientOptions): Color4;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param options Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static gradient(...args: unknown[]): Color4 {
        const options: ColorGradientOptions =
            args.length === 1 && isColorGradientOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ stops: args[0], t: args[1] } as ColorGradientOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), stops: args[0], t: args[1] } as ColorGradientOptions)
            : (() => {
                  throw new TypeError(`gradient: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).gradient(options)).value;
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static gradientChannel(stops: ColorStop[]): Channel2d;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param options The remaining options (`count`, `end`, `repeat`, `space`, `start`).
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static gradientChannel(stops: ColorStop[], options?: Omit<ColorGradientChannelOptions, 'stops'>): Channel2d;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param options Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static gradientChannel(options: ColorGradientChannelOptions): Channel2d;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param options Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static gradientChannel(...args: unknown[]): Channel2d {
        const options: ColorGradientChannelOptions =
            args.length === 1 && isColorGradientChannelOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ stops: args[0] } as ColorGradientChannelOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), stops: args[0] } as ColorGradientChannelOptions)
            : (() => {
                  throw new TypeError(`gradientChannel: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).gradientChannel(options)).value;
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param color The input color.
     *
     * @returns The color with HSL saturation removed
     */
    static grayscale(color: Color4): Color4;
    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param options Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @returns The color with HSL saturation removed
     */
    static grayscale(options: ColorGrayscaleOptions): Color4;
    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param options Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @returns The color with HSL saturation removed
     */
    static grayscale(...args: unknown[]): Color4 {
        const options: ColorGrayscaleOptions =
            args.length === 1 && isColorGrayscaleOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorGrayscaleOptions)
            : (() => {
                  throw new TypeError(`grayscale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).grayscale(options)).value;
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param color The input color.
     *
     * @returns The color with RGB channels inverted
     */
    static invert(color: Color4): Color4;
    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param options Invert RGB channels while keeping alpha unchanged.
     *
     * @returns The color with RGB channels inverted
     */
    static invert(options: ColorInvertOptions): Color4;
    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param options Invert RGB channels while keeping alpha unchanged.
     *
     * @returns The color with RGB channels inverted
     */
    static invert(...args: unknown[]): Color4 {
        const options: ColorInvertOptions =
            args.length === 1 && isColorInvertOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorInvertOptions)
            : (() => {
                  throw new TypeError(`invert: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).invert(options)).value;
    }

    /**
     * Linearly interpolate between two colors.
     *
     * @param a The color at `t = 0`.
     * @param b The color at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Linearly interpolate between two colors.
     */
    static lerp(a: Color4, b: Color4, t: number): Color4;
    /**
     * Linearly interpolate between two colors.
     *
     * @param options Linearly interpolate between two colors.
     *
     * @returns Linearly interpolate between two colors.
     */
    static lerp(options: ColorLerpOptions): Color4;
    /**
     * Linearly interpolate between two colors.
     *
     * @param options Linearly interpolate between two colors.
     *
     * @returns Linearly interpolate between two colors.
     */
    static lerp(...args: unknown[]): Color4 {
        const options: ColorLerpOptions =
            args.length === 1 && isColorLerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as ColorLerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).lerp(options)).value;
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL lightness raised
     */
    static lighten(color: Color4, amount: number): Color4;
    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param options Raise a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness raised
     */
    static lighten(options: ColorLightenOptions): Color4;
    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param options Raise a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness raised
     */
    static lighten(...args: unknown[]): Color4 {
        const options: ColorLightenOptions =
            args.length === 1 && isColorLightenOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorLightenOptions)
            : (() => {
                  throw new TypeError(`lighten: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).lighten(options)).value;
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param color The input color.
     * @param other The second color.
     *
     * @returns The blended color
     */
    static mix(color: Color4, other: Color4): Color4;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param color The input color.
     * @param other The second color.
     * @param options The remaining options (`space`, `weight`).
     *
     * @returns The blended color
     */
    static mix(color: Color4, other: Color4, options?: Omit<ColorMixOptions, 'color' | 'other'>): Color4;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param options Blend two colors using a weighted mix that accounts for alpha.
     *
     * @returns The blended color
     */
    static mix(options: ColorMixOptions): Color4;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param options Blend two colors using a weighted mix that accounts for alpha.
     *
     * @returns The blended color
     */
    static mix(...args: unknown[]): Color4 {
        const options: ColorMixOptions =
            args.length === 1 && isColorMixOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], other: args[1] } as ColorMixOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), color: args[0], other: args[1] } as ColorMixOptions)
            : (() => {
                  throw new TypeError(`mix: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).mix(options)).value;
    }

    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @param color The input color.
     * @param factor The RGB multiplier.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static multiplyRgb(color: Color4, factor: number): Color4;
    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @param options Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static multiplyRgb(options: ColorMultiplyRgbOptions): Color4;
    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @param options Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static multiplyRgb(...args: unknown[]): Color4 {
        const options: ColorMultiplyRgbOptions =
            args.length === 1 && isColorMultiplyRgbOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], factor: args[1] } as ColorMultiplyRgbOptions)
            : (() => {
                  throw new TypeError(`multiplyRgb: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).multiplyRgb(options)).value;
    }

    /**
     * Return a named color from the OpenTK palette.
     *
     * @param name The palette color name.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static named(name: ColorName): Color4;
    /**
     * Return a named color from the OpenTK palette.
     *
     * @param options Return a named color from the OpenTK palette.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static named(options: ColorNamedOptions): Color4;
    /**
     * Return a named color from the OpenTK palette.
     *
     * @param options Return a named color from the OpenTK palette.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static named(...args: unknown[]): Color4 {
        const options: ColorNamedOptions =
            args.length === 1 && isColorNamedOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as ColorNamedOptions)
            : (() => {
                  throw new TypeError(`named: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).named(options)).value;
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param color The input color.
     * @param delta The per-component delta.
     *
     * @returns The color with the component delta applied
     */
    static offset(color: Color4, delta: Vector4): Color4;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param color The input color.
     * @param delta The per-component delta.
     * @param options The remaining options (`space`).
     *
     * @returns The color with the component delta applied
     */
    static offset(color: Color4, delta: Vector4, options?: Omit<ColorOffsetOptions, 'color' | 'delta'>): Color4;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param options Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @returns The color with the component delta applied
     */
    static offset(options: ColorOffsetOptions): Color4;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param options Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @returns The color with the component delta applied
     */
    static offset(...args: unknown[]): Color4 {
        const options: ColorOffsetOptions =
            args.length === 1 && isColorOffsetOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], delta: args[1] } as ColorOffsetOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), color: args[0], delta: args[1] } as ColorOffsetOptions)
            : (() => {
                  throw new TypeError(`offset: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).offset(options)).value;
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param channel The color keyframe channel.
     * @param delta The per-component delta.
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static offsetChannel(channel: Channel2d, delta: Vector4): Channel2d;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param channel The color keyframe channel.
     * @param delta The per-component delta.
     * @param options The remaining options (`space`).
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static offsetChannel(channel: Channel2d, delta: Vector4, options?: Omit<ColorOffsetChannelOptions, 'channel' | 'delta'>): Channel2d;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param options Offset every keyframe in a color channel by a per-component delta.
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static offsetChannel(options: ColorOffsetChannelOptions): Channel2d;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param options Offset every keyframe in a color channel by a per-component delta.
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static offsetChannel(...args: unknown[]): Channel2d {
        const options: ColorOffsetChannelOptions =
            args.length === 1 && isColorOffsetChannelOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ channel: args[0], delta: args[1] } as ColorOffsetChannelOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), channel: args[0], delta: args[1] } as ColorOffsetChannelOptions)
            : (() => {
                  throw new TypeError(`offsetChannel: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).offsetChannel(options)).value;
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with increased alpha
     */
    static opacify(color: Color4, amount: number): Color4;
    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param options Increase a color's alpha channel by the given amount.
     *
     * @returns The color with increased alpha
     */
    static opacify(options: ColorOpacifyOptions): Color4;
    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param options Increase a color's alpha channel by the given amount.
     *
     * @returns The color with increased alpha
     */
    static opacify(...args: unknown[]): Color4 {
        const options: ColorOpacifyOptions =
            args.length === 1 && isColorOpacifyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorOpacifyOptions)
            : (() => {
                  throw new TypeError(`opacify: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).opacify(options)).value;
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     *
     * @returns The color with seeded jitter applied
     */
    static randomize(color: Color4): Color4;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param options The remaining options (`max`, `min`, `seed`, `space`).
     *
     * @returns The color with seeded jitter applied
     */
    static randomize(color: Color4, options?: Omit<ColorRandomizeOptions, 'color'>): Color4;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param options Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @returns The color with seeded jitter applied
     */
    static randomize(options: ColorRandomizeOptions): Color4;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param options Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @returns The color with seeded jitter applied
     */
    static randomize(...args: unknown[]): Color4 {
        const options: ColorRandomizeOptions =
            args.length === 1 && isColorRandomizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorRandomizeOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), color: args[0] } as ColorRandomizeOptions)
            : (() => {
                  throw new TypeError(`randomize: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).randomize(options)).value;
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static randomizeChannel(channel: Channel2d): Channel2d;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param options The remaining options (`max`, `min`, `seed`, `space`).
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static randomizeChannel(channel: Channel2d, options?: Omit<ColorRandomizeChannelOptions, 'channel'>): Channel2d;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param options Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static randomizeChannel(options: ColorRandomizeChannelOptions): Channel2d;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param options Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static randomizeChannel(...args: unknown[]): Channel2d {
        const options: ColorRandomizeChannelOptions =
            args.length === 1 && isColorRandomizeChannelOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ channel: args[0] } as ColorRandomizeChannelOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as ColorRandomizeChannelOptions)
            : (() => {
                  throw new TypeError(`randomizeChannel: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).randomizeChannel(options)).value;
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param color The input color.
     * @param degrees The hue rotation in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static rotateHue(color: Color4, degrees: number): Color4;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static rotateHue(options: ColorRotateHueOptions): Color4;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static rotateHue(...args: unknown[]): Color4 {
        const options: ColorRotateHueOptions =
            args.length === 1 && isColorRotateHueOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], degrees: args[1] } as ColorRotateHueOptions)
            : (() => {
                  throw new TypeError(`rotateHue: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).rotateHue(options)).value;
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL saturation raised
     */
    static saturate(color: Color4, amount: number): Color4;
    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param options Raise a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation raised
     */
    static saturate(options: ColorSaturateOptions): Color4;
    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param options Raise a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation raised
     */
    static saturate(...args: unknown[]): Color4 {
        const options: ColorSaturateOptions =
            args.length === 1 && isColorSaturateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorSaturateOptions)
            : (() => {
                  throw new TypeError(`saturate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).saturate(options)).value;
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param color The input color.
     * @param factor The per-component factor.
     *
     * @returns The color with the component factors applied
     */
    static scale(color: Color4, factor: Vector4): Color4;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param color The input color.
     * @param factor The per-component factor.
     * @param options The remaining options (`space`).
     *
     * @returns The color with the component factors applied
     */
    static scale(color: Color4, factor: Vector4, options?: Omit<ColorScaleOptions, 'color' | 'factor'>): Color4;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param options Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @returns The color with the component factors applied
     */
    static scale(options: ColorScaleOptions): Color4;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param options Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @returns The color with the component factors applied
     */
    static scale(...args: unknown[]): Color4 {
        const options: ColorScaleOptions =
            args.length === 1 && isColorScaleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], factor: args[1] } as ColorScaleOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), color: args[0], factor: args[1] } as ColorScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).scale(options)).value;
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param channel The color keyframe channel.
     * @param factor The per-component factor.
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static scaleChannel(channel: Channel2d, factor: Vector4): Channel2d;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param channel The color keyframe channel.
     * @param factor The per-component factor.
     * @param options The remaining options (`space`).
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static scaleChannel(channel: Channel2d, factor: Vector4, options?: Omit<ColorScaleChannelOptions, 'channel' | 'factor'>): Channel2d;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param options Multiply every keyframe of a color channel by a per-component factor.
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static scaleChannel(options: ColorScaleChannelOptions): Channel2d;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param options Multiply every keyframe of a color channel by a per-component factor.
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static scaleChannel(...args: unknown[]): Channel2d {
        const options: ColorScaleChannelOptions =
            args.length === 1 && isColorScaleChannelOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ channel: args[0], factor: args[1] } as ColorScaleChannelOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), channel: args[0], factor: args[1] } as ColorScaleChannelOptions)
            : (() => {
                  throw new TypeError(`scaleChannel: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).scaleChannel(options)).value;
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
    static setComponent(color: Color4, component: number, value: number): Color4;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param color The input color.
     * @param component The component index.
     * @param value The new component value.
     * @param options The remaining options (`space`).
     *
     * @returns The color with the selected component replaced
     */
    static setComponent(color: Color4, component: number, value: number, options?: Omit<ColorSetComponentOptions, 'color' | 'component' | 'value'>): Color4;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param options Replace one component of a color in the chosen color space.
     *
     * @returns The color with the selected component replaced
     */
    static setComponent(options: ColorSetComponentOptions): Color4;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param options Replace one component of a color in the chosen color space.
     *
     * @returns The color with the selected component replaced
     */
    static setComponent(...args: unknown[]): Color4 {
        const options: ColorSetComponentOptions =
            args.length === 1 && isColorSetComponentOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ color: args[0], component: args[1], value: args[2] } as ColorSetComponentOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), color: args[0], component: args[1], value: args[2] } as ColorSetComponentOptions)
            : (() => {
                  throw new TypeError(`setComponent: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).setComponent(options)).value;
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param color The input color.
     *
     * @returns The color mixed toward black
     */
    static shade(color: Color4): Color4;
    /**
     * Mix a color toward black by the given weight.
     *
     * @param color The input color.
     * @param options The remaining options (`space`, `weight`).
     *
     * @returns The color mixed toward black
     */
    static shade(color: Color4, options?: Omit<ColorShadeOptions, 'color'>): Color4;
    /**
     * Mix a color toward black by the given weight.
     *
     * @param options Mix a color toward black by the given weight.
     *
     * @returns The color mixed toward black
     */
    static shade(options: ColorShadeOptions): Color4;
    /**
     * Mix a color toward black by the given weight.
     *
     * @param options Mix a color toward black by the given weight.
     *
     * @returns The color mixed toward black
     */
    static shade(...args: unknown[]): Color4 {
        const options: ColorShadeOptions =
            args.length === 1 && isColorShadeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorShadeOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), color: args[0] } as ColorShadeOptions)
            : (() => {
                  throw new TypeError(`shade: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).shade(options)).value;
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param color The input color.
     *
     * @returns The color mixed toward white
     */
    static tint(color: Color4): Color4;
    /**
     * Mix a color toward white by the given weight.
     *
     * @param color The input color.
     * @param options The remaining options (`space`, `weight`).
     *
     * @returns The color mixed toward white
     */
    static tint(color: Color4, options?: Omit<ColorTintOptions, 'color'>): Color4;
    /**
     * Mix a color toward white by the given weight.
     *
     * @param options Mix a color toward white by the given weight.
     *
     * @returns The color mixed toward white
     */
    static tint(options: ColorTintOptions): Color4;
    /**
     * Mix a color toward white by the given weight.
     *
     * @param options Mix a color toward white by the given weight.
     *
     * @returns The color mixed toward white
     */
    static tint(...args: unknown[]): Color4 {
        const options: ColorTintOptions =
            args.length === 1 && isColorTintOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorTintOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), color: args[0] } as ColorTintOptions)
            : (() => {
                  throw new TypeError(`tint: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).tint(options)).value;
    }

    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @param color The input color.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static toHsl(color: Color4): Vector4;
    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @param options Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static toHsl(options: ColorToHslOptions): Vector4;
    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @param options Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static toHsl(...args: unknown[]): Vector4 {
        const options: ColorToHslOptions =
            args.length === 1 && isColorToHslOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorToHslOptions)
            : (() => {
                  throw new TypeError(`toHsl: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).toHsl(options)).value;
    }

    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * @param color The input color.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static toRgba8(color: Color4): RgbaColor;
    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * @param options Convert a color to 8-bit RGBA channels.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static toRgba8(options: ColorToRgba8Options): RgbaColor;
    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * @param options Convert a color to 8-bit RGBA channels.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static toRgba8(...args: unknown[]): RgbaColor {
        const options: ColorToRgba8Options =
            args.length === 1 && isColorToRgba8Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorToRgba8Options)
            : (() => {
                  throw new TypeError(`toRgba8: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).toRgba8(options)).value;
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param color The input color.
     *
     * @returns The color components in the requested color space
     */
    static toSpace(color: Color4): number[];
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param color The input color.
     * @param options The remaining options (`space`).
     *
     * @returns The color components in the requested color space
     */
    static toSpace(color: Color4, options?: Omit<ColorToSpaceOptions, 'color'>): number[];
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param options Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @returns The color components in the requested color space
     */
    static toSpace(options: ColorToSpaceOptions): number[];
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param options Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @returns The color components in the requested color space
     */
    static toSpace(...args: unknown[]): number[] {
        const options: ColorToSpaceOptions =
            args.length === 1 && isColorToSpaceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorToSpaceOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), color: args[0] } as ColorToSpaceOptions)
            : (() => {
                  throw new TypeError(`toSpace: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).toSpace(options)).value;
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with decreased alpha
     */
    static transparentize(color: Color4, amount: number): Color4;
    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param options Decrease a color's alpha channel by the given amount.
     *
     * @returns The color with decreased alpha
     */
    static transparentize(options: ColorTransparentizeOptions): Color4;
    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param options Decrease a color's alpha channel by the given amount.
     *
     * @returns The color with decreased alpha
     */
    static transparentize(...args: unknown[]): Color4 {
        const options: ColorTransparentizeOptions =
            args.length === 1 && isColorTransparentizeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorTransparentizeOptions)
            : (() => {
                  throw new TypeError(`transparentize: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).transparentize(options)).value;
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param color The input color.
     * @param alpha The target alpha.
     *
     * @returns The color with alpha set to the requested value
     */
    static withAlpha(color: Color4, alpha: number): Color4;
    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param options Return a color with its alpha channel set to the given value.
     *
     * @returns The color with alpha set to the requested value
     */
    static withAlpha(options: ColorWithAlphaOptions): Color4;
    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param options Return a color with its alpha channel set to the given value.
     *
     * @returns The color with alpha set to the requested value
     */
    static withAlpha(...args: unknown[]): Color4 {
        const options: ColorWithAlphaOptions =
            args.length === 1 && isColorWithAlphaOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], alpha: args[1] } as ColorWithAlphaOptions)
            : (() => {
                  throw new TypeError(`withAlpha: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ColorAPI(this.configuration).withAlpha(options)).value;
    }
}
