import type { Configuration } from '../../../runtime';
import { ColorAPI } from '../../../api/color/ColorAPI';
import { syncBridgeCall } from '../../../bridge';
import type { Channel2d } from '../../../models/keyframe/Channel2d';
import type { Color4 } from '../../../models/color/Color4';
import type { ColorApplyOp } from '../../../models/color/ColorApplyOp';
import type { ColorName } from '../../../models/color/ColorName';
import type { ColorStop } from '../../../models/color/ColorStop';
import type { RgbaColor } from '../../../models/color/RgbaColor';
import type { Vector4 } from '../../../models/core/Vector4';
import { ChannelResultFromJSON } from '../../../models/api/keyframe/ChannelResult';
import { ColorAdjustHueRequestToJSON } from '../../../models/api/color/ColorAdjustHueRequest';
import { ColorApplyChannelRequestToJSON } from '../../../models/api/color/ColorApplyChannelRequest';
import { ColorApplyRequestToJSON } from '../../../models/api/color/ColorApplyRequest';
import { ColorComplementRequestToJSON } from '../../../models/api/color/ColorComplementRequest';
import { ColorDarkenRequestToJSON } from '../../../models/api/color/ColorDarkenRequest';
import { ColorDesaturateRequestToJSON } from '../../../models/api/color/ColorDesaturateRequest';
import { ColorFadeInRequestToJSON } from '../../../models/api/color/ColorFadeInRequest';
import { ColorFadeOutRequestToJSON } from '../../../models/api/color/ColorFadeOutRequest';
import { ColorFadeRequestToJSON } from '../../../models/api/color/ColorFadeRequest';
import { ColorFromHsbRequestToJSON } from '../../../models/api/color/ColorFromHsbRequest';
import { ColorFromHslRequestToJSON } from '../../../models/api/color/ColorFromHslRequest';
import { ColorFromSpaceRequestToJSON } from '../../../models/api/color/ColorFromSpaceRequest';
import { ColorGradientChannelRequestToJSON } from '../../../models/api/color/ColorGradientChannelRequest';
import { ColorGradientRequestToJSON } from '../../../models/api/color/ColorGradientRequest';
import { ColorGrayscaleRequestToJSON } from '../../../models/api/color/ColorGrayscaleRequest';
import { ColorInvertRequestToJSON } from '../../../models/api/color/ColorInvertRequest';
import { ColorLerpRequestToJSON } from '../../../models/api/color/ColorLerpRequest';
import { ColorLightenRequestToJSON } from '../../../models/api/color/ColorLightenRequest';
import { ColorMixRequestToJSON } from '../../../models/api/color/ColorMixRequest';
import { ColorMultiplyRgbRequestToJSON } from '../../../models/api/color/ColorMultiplyRgbRequest';
import { ColorNamedRequestToJSON } from '../../../models/api/color/ColorNamedRequest';
import { ColorOffsetChannelRequestToJSON } from '../../../models/api/color/ColorOffsetChannelRequest';
import { ColorOffsetRequestToJSON } from '../../../models/api/color/ColorOffsetRequest';
import { ColorOpacifyRequestToJSON } from '../../../models/api/color/ColorOpacifyRequest';
import { ColorRandomizeChannelRequestToJSON } from '../../../models/api/color/ColorRandomizeChannelRequest';
import { ColorRandomizeRequestToJSON } from '../../../models/api/color/ColorRandomizeRequest';
import { ColorResultFromJSON } from '../../../models/api/color/ColorResult';
import { ColorRotateHueRequestToJSON } from '../../../models/api/color/ColorRotateHueRequest';
import { ColorSaturateRequestToJSON } from '../../../models/api/color/ColorSaturateRequest';
import { ColorScaleChannelRequestToJSON } from '../../../models/api/color/ColorScaleChannelRequest';
import { ColorScaleRequestToJSON } from '../../../models/api/color/ColorScaleRequest';
import { ColorSetComponentRequestToJSON } from '../../../models/api/color/ColorSetComponentRequest';
import { ColorShadeRequestToJSON } from '../../../models/api/color/ColorShadeRequest';
import { ColorTintRequestToJSON } from '../../../models/api/color/ColorTintRequest';
import { ColorToHslRequestToJSON } from '../../../models/api/color/ColorToHslRequest';
import { ColorToRgba8RequestToJSON } from '../../../models/api/color/ColorToRgba8Request';
import { ColorToSpaceRequestToJSON } from '../../../models/api/color/ColorToSpaceRequest';
import { ColorTransparentizeRequestToJSON } from '../../../models/api/color/ColorTransparentizeRequest';
import { ColorWithAlphaRequestToJSON } from '../../../models/api/color/ColorWithAlphaRequest';
import { HelperRequestToJSON } from '../../../models/api/core/HelperRequest';
import { HelperResultFromJSON } from '../../../models/api/core/HelperResult';
import { NumberListResultFromJSON } from '../../../models/api/core/NumberListResult';
import { RgbaColorResultFromJSON } from '../../../models/api/color/RgbaColorResult';
import { Vector4ResultFromJSON } from '../../../models/api/core/Vector4Result';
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
    static async adjustHue(...args: unknown[]): Promise<Color4> {
        const options: ColorAdjustHueOptions =
            args.length === 1 && isColorAdjustHueOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], degrees: args[1] } as ColorAdjustHueOptions)
            : (() => {
                  throw new TypeError(`adjustHue: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).adjustHue(options)).value;
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * Synchronous variant of `adjustHue`.
     *
     * @param color The input color.
     * @param degrees The hue rotation in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static adjustHueSync(color: Color4, degrees: number): Color4;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * Synchronous variant of `adjustHue`.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static adjustHueSync(options: ColorAdjustHueOptions): Color4;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * Synchronous variant of `adjustHue`.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static adjustHueSync(...args: unknown[]): Color4 {
        const options: ColorAdjustHueOptions =
            args.length === 1 && isColorAdjustHueOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], degrees: args[1] } as ColorAdjustHueOptions)
            : (() => {
                  throw new TypeError(`adjustHue: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.adjustHue', ColorAdjustHueRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`alpha`, `amount`, `component`, `degrees`, `other`, `space`, `value`, `weight`).
     *
     * @returns The color after applying the named operation
     */
    static async apply(color: Color4, op: ColorApplyOp, options?: Omit<ColorApplyOptions, 'color' | 'op'>): Promise<Color4>;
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
    static async apply(...args: unknown[]): Promise<Color4> {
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
        return (await new ColorAPI(this.configuration).apply(options)).value;
    }

    /**
     * Apply a named color operation to a single color.
     *
     * Synchronous variant of `apply`.
     *
     * @param color The input color.
     * @param op The named color operation.
     *
     * @returns The color after applying the named operation
     */
    static applySync(color: Color4, op: ColorApplyOp): Color4;
    /**
     * Apply a named color operation to a single color.
     *
     * Synchronous variant of `apply`.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param options The remaining options (`alpha`, `amount`, `component`, `degrees`, `other`, `space`, `value`, `weight`).
     *
     * @returns The color after applying the named operation
     */
    static applySync(color: Color4, op: ColorApplyOp, options?: Omit<ColorApplyOptions, 'color' | 'op'>): Color4;
    /**
     * Apply a named color operation to a single color.
     *
     * Synchronous variant of `apply`.
     *
     * @param options Apply a named color operation to a single color.
     *
     * @returns The color after applying the named operation
     */
    static applySync(options: ColorApplyOptions): Color4;
    /**
     * Apply a named color operation to a single color.
     *
     * Synchronous variant of `apply`.
     *
     * @param options Apply a named color operation to a single color.
     *
     * @returns The color after applying the named operation
     */
    static applySync(...args: unknown[]): Color4 {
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
        return (syncBridgeCall(this.configuration, 'Color.apply', ColorApplyRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`alpha`, `amount`, `component`, `degrees`, `other`, `space`, `value`, `weight`).
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static async applyChannel(channel: Channel2d, op: ColorApplyOp, options?: Omit<ColorApplyChannelOptions, 'channel' | 'op'>): Promise<Channel2d>;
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
    static async applyChannel(...args: unknown[]): Promise<Channel2d> {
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
        return (await new ColorAPI(this.configuration).applyChannel(options)).value;
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * Synchronous variant of `applyChannel`.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static applyChannelSync(channel: Channel2d, op: ColorApplyOp): Channel2d;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * Synchronous variant of `applyChannel`.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param options The remaining options (`alpha`, `amount`, `component`, `degrees`, `other`, `space`, `value`, `weight`).
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static applyChannelSync(channel: Channel2d, op: ColorApplyOp, options?: Omit<ColorApplyChannelOptions, 'channel' | 'op'>): Channel2d;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * Synchronous variant of `applyChannel`.
     *
     * @param options Apply a named color operation to every keyframe in a color channel.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static applyChannelSync(options: ColorApplyChannelOptions): Channel2d;
    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * Synchronous variant of `applyChannel`.
     *
     * @param options Apply a named color operation to every keyframe in a color channel.
     *
     * @returns The color channel after applying the named operation to every keyframe
     */
    static applyChannelSync(...args: unknown[]): Channel2d {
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
        return (syncBridgeCall(this.configuration, 'Color.applyChannel', ColorApplyChannelRequestToJSON(options), ChannelResultFromJSON)).value;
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
    static async call(...args: unknown[]): Promise<unknown> {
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
        return (await new ColorAPI(this.configuration).call(options)).value;
    }

    /**
     * Dispatch a raw color helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static callSync(name: string): unknown;
    /**
     * Dispatch a raw color helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static callSync(name: string, input: unknown): unknown;
    /**
     * Dispatch a raw color helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static callSync(options: HelperOptions): unknown;
    /**
     * Dispatch a raw color helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The color, color channel, or component tuple returned by the invoked color helper
     */
    static callSync(...args: unknown[]): unknown {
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
        return (syncBridgeCall(this.configuration, 'Color.call', HelperRequestToJSON(options), HelperResultFromJSON)).value;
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
    static async complement(...args: unknown[]): Promise<Color4> {
        const options: ColorComplementOptions =
            args.length === 1 && isColorComplementOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorComplementOptions)
            : (() => {
                  throw new TypeError(`complement: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).complement(options)).value;
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * Synchronous variant of `complement`.
     *
     * @param color The input color.
     *
     * @returns The complementary color, 180 degrees around the hue wheel
     */
    static complementSync(color: Color4): Color4;
    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * Synchronous variant of `complement`.
     *
     * @param options Return the color with its HSL hue rotated by 180 degrees.
     *
     * @returns The complementary color, 180 degrees around the hue wheel
     */
    static complementSync(options: ColorComplementOptions): Color4;
    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * Synchronous variant of `complement`.
     *
     * @param options Return the color with its HSL hue rotated by 180 degrees.
     *
     * @returns The complementary color, 180 degrees around the hue wheel
     */
    static complementSync(...args: unknown[]): Color4 {
        const options: ColorComplementOptions =
            args.length === 1 && isColorComplementOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorComplementOptions)
            : (() => {
                  throw new TypeError(`complement: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.complement', ColorComplementRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL lightness reduced
     */
    static async darken(color: Color4, amount: number): Promise<Color4>;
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
    static async darken(...args: unknown[]): Promise<Color4> {
        const options: ColorDarkenOptions =
            args.length === 1 && isColorDarkenOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorDarkenOptions)
            : (() => {
                  throw new TypeError(`darken: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).darken(options)).value;
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * Synchronous variant of `darken`.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL lightness reduced
     */
    static darkenSync(color: Color4, amount: number): Color4;
    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * Synchronous variant of `darken`.
     *
     * @param options Reduce a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness reduced
     */
    static darkenSync(options: ColorDarkenOptions): Color4;
    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * Synchronous variant of `darken`.
     *
     * @param options Reduce a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness reduced
     */
    static darkenSync(...args: unknown[]): Color4 {
        const options: ColorDarkenOptions =
            args.length === 1 && isColorDarkenOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorDarkenOptions)
            : (() => {
                  throw new TypeError(`darken: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.darken', ColorDarkenRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL saturation reduced
     */
    static async desaturate(color: Color4, amount: number): Promise<Color4>;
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
    static async desaturate(...args: unknown[]): Promise<Color4> {
        const options: ColorDesaturateOptions =
            args.length === 1 && isColorDesaturateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorDesaturateOptions)
            : (() => {
                  throw new TypeError(`desaturate: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).desaturate(options)).value;
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * Synchronous variant of `desaturate`.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL saturation reduced
     */
    static desaturateSync(color: Color4, amount: number): Color4;
    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * Synchronous variant of `desaturate`.
     *
     * @param options Reduce a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation reduced
     */
    static desaturateSync(options: ColorDesaturateOptions): Color4;
    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * Synchronous variant of `desaturate`.
     *
     * @param options Reduce a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation reduced
     */
    static desaturateSync(...args: unknown[]): Color4 {
        const options: ColorDesaturateOptions =
            args.length === 1 && isColorDesaturateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorDesaturateOptions)
            : (() => {
                  throw new TypeError(`desaturate: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.desaturate', ColorDesaturateRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param color The input color.
     * @param alpha The target alpha.
     *
     * @returns The color with alpha set to the requested value
     */
    static async fade(color: Color4, alpha: number): Promise<Color4>;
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
    static async fade(...args: unknown[]): Promise<Color4> {
        const options: ColorFadeOptions =
            args.length === 1 && isColorFadeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], alpha: args[1] } as ColorFadeOptions)
            : (() => {
                  throw new TypeError(`fade: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).fade(options)).value;
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * Synchronous variant of `fade`.
     *
     * @param color The input color.
     * @param alpha The target alpha.
     *
     * @returns The color with alpha set to the requested value
     */
    static fadeSync(color: Color4, alpha: number): Color4;
    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * Synchronous variant of `fade`.
     *
     * @param options Set a color's alpha channel to the given alpha value.
     *
     * @returns The color with alpha set to the requested value
     */
    static fadeSync(options: ColorFadeOptions): Color4;
    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * Synchronous variant of `fade`.
     *
     * @param options Set a color's alpha channel to the given alpha value.
     *
     * @returns The color with alpha set to the requested value
     */
    static fadeSync(...args: unknown[]): Color4 {
        const options: ColorFadeOptions =
            args.length === 1 && isColorFadeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], alpha: args[1] } as ColorFadeOptions)
            : (() => {
                  throw new TypeError(`fade: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.fade', ColorFadeRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with raised alpha
     */
    static async fadeIn(color: Color4, amount: number): Promise<Color4>;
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
    static async fadeIn(...args: unknown[]): Promise<Color4> {
        const options: ColorFadeInOptions =
            args.length === 1 && isColorFadeInOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorFadeInOptions)
            : (() => {
                  throw new TypeError(`fadeIn: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).fadeIn(options)).value;
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * Synchronous variant of `fadeIn`.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with raised alpha
     */
    static fadeInSync(color: Color4, amount: number): Color4;
    /**
     * Raise a color's alpha channel by the given amount.
     *
     * Synchronous variant of `fadeIn`.
     *
     * @param options Raise a color's alpha channel by the given amount.
     *
     * @returns The color with raised alpha
     */
    static fadeInSync(options: ColorFadeInOptions): Color4;
    /**
     * Raise a color's alpha channel by the given amount.
     *
     * Synchronous variant of `fadeIn`.
     *
     * @param options Raise a color's alpha channel by the given amount.
     *
     * @returns The color with raised alpha
     */
    static fadeInSync(...args: unknown[]): Color4 {
        const options: ColorFadeInOptions =
            args.length === 1 && isColorFadeInOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorFadeInOptions)
            : (() => {
                  throw new TypeError(`fadeIn: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.fadeIn', ColorFadeInRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with lowered alpha
     */
    static async fadeOut(color: Color4, amount: number): Promise<Color4>;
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
    static async fadeOut(...args: unknown[]): Promise<Color4> {
        const options: ColorFadeOutOptions =
            args.length === 1 && isColorFadeOutOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorFadeOutOptions)
            : (() => {
                  throw new TypeError(`fadeOut: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).fadeOut(options)).value;
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * Synchronous variant of `fadeOut`.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with lowered alpha
     */
    static fadeOutSync(color: Color4, amount: number): Color4;
    /**
     * Lower a color's alpha channel by the given amount.
     *
     * Synchronous variant of `fadeOut`.
     *
     * @param options Lower a color's alpha channel by the given amount.
     *
     * @returns The color with lowered alpha
     */
    static fadeOutSync(options: ColorFadeOutOptions): Color4;
    /**
     * Lower a color's alpha channel by the given amount.
     *
     * Synchronous variant of `fadeOut`.
     *
     * @param options Lower a color's alpha channel by the given amount.
     *
     * @returns The color with lowered alpha
     */
    static fadeOutSync(...args: unknown[]): Color4 {
        const options: ColorFadeOutOptions =
            args.length === 1 && isColorFadeOutOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorFadeOutOptions)
            : (() => {
                  throw new TypeError(`fadeOut: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.fadeOut', ColorFadeOutRequestToJSON(options), ColorResultFromJSON)).value;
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
    static async fromHsb(hue: number, saturation: number, brightness: number, alpha: number): Promise<Color4>;
    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * @param options Build a color from hue/saturation/brightness/alpha components.
     *
     * @returns Build a color from hue/saturation/brightness/alpha components.
     */
    static async fromHsb(options: ColorFromHsbOptions): Promise<Color4>;
    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * @param options Build a color from hue/saturation/brightness/alpha components.
     *
     * @returns Build a color from hue/saturation/brightness/alpha components.
     */
    static async fromHsb(...args: unknown[]): Promise<Color4> {
        const options: ColorFromHsbOptions =
            args.length === 1 && isColorFromHsbOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ hue: args[0], saturation: args[1], brightness: args[2], alpha: args[3] } as ColorFromHsbOptions)
            : (() => {
                  throw new TypeError(`fromHsb: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).fromHsb(options)).value;
    }

    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * Synchronous variant of `fromHsb`.
     *
     * @param hue The hue in turns.
     * @param saturation The saturation.
     * @param brightness The brightness.
     * @param alpha The alpha.
     *
     * @returns Build a color from hue/saturation/brightness/alpha components.
     */
    static fromHsbSync(hue: number, saturation: number, brightness: number, alpha: number): Color4;
    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * Synchronous variant of `fromHsb`.
     *
     * @param options Build a color from hue/saturation/brightness/alpha components.
     *
     * @returns Build a color from hue/saturation/brightness/alpha components.
     */
    static fromHsbSync(options: ColorFromHsbOptions): Color4;
    /**
     * Build a color from hue/saturation/brightness/alpha components.
     *
     * Synchronous variant of `fromHsb`.
     *
     * @param options Build a color from hue/saturation/brightness/alpha components.
     *
     * @returns Build a color from hue/saturation/brightness/alpha components.
     */
    static fromHsbSync(...args: unknown[]): Color4 {
        const options: ColorFromHsbOptions =
            args.length === 1 && isColorFromHsbOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ hue: args[0], saturation: args[1], brightness: args[2], alpha: args[3] } as ColorFromHsbOptions)
            : (() => {
                  throw new TypeError(`fromHsb: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.fromHsb', ColorFromHsbRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @param hsl The hue/saturation/lightness/alpha vector.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static async fromHsl(hsl: Vector4): Promise<Color4>;
    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @param options Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static async fromHsl(options: ColorFromHslOptions): Promise<Color4>;
    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @param options Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static async fromHsl(...args: unknown[]): Promise<Color4> {
        const options: ColorFromHslOptions =
            args.length === 1 && isColorFromHslOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ hsl: args[0] } as ColorFromHslOptions)
            : (() => {
                  throw new TypeError(`fromHsl: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).fromHsl(options)).value;
    }

    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * Synchronous variant of `fromHsl`.
     *
     * @param hsl The hue/saturation/lightness/alpha vector.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static fromHslSync(hsl: Vector4): Color4;
    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * Synchronous variant of `fromHsl`.
     *
     * @param options Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static fromHslSync(options: ColorFromHslOptions): Color4;
    /**
     * Build a color from an HSL vector `[h, s, l, a]`.
     *
     * Synchronous variant of `fromHsl`.
     *
     * @param options Build a color from an HSL vector `[h, s, l, a]`.
     *
     * @returns Build a color from an HSL vector `[h, s, l, a]`.
     */
    static fromHslSync(...args: unknown[]): Color4 {
        const options: ColorFromHslOptions =
            args.length === 1 && isColorFromHslOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ hsl: args[0] } as ColorFromHslOptions)
            : (() => {
                  throw new TypeError(`fromHsl: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.fromHsl', ColorFromHslRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`space`).
     *
     * @returns The color converted from the requested color space
     */
    static async fromSpace(value: Vector4, options?: Omit<ColorFromSpaceOptions, 'value'>): Promise<Color4>;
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
    static async fromSpace(...args: unknown[]): Promise<Color4> {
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
        return (await new ColorAPI(this.configuration).fromSpace(options)).value;
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * Synchronous variant of `fromSpace`.
     *
     * @param value The color components in the source space.
     *
     * @returns The color converted from the requested color space
     */
    static fromSpaceSync(value: Vector4): Color4;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * Synchronous variant of `fromSpace`.
     *
     * @param value The color components in the source space.
     * @param options The remaining options (`space`).
     *
     * @returns The color converted from the requested color space
     */
    static fromSpaceSync(value: Vector4, options?: Omit<ColorFromSpaceOptions, 'value'>): Color4;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * Synchronous variant of `fromSpace`.
     *
     * @param options Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @returns The color converted from the requested color space
     */
    static fromSpaceSync(options: ColorFromSpaceOptions): Color4;
    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * Synchronous variant of `fromSpace`.
     *
     * @param options Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @returns The color converted from the requested color space
     */
    static fromSpaceSync(...args: unknown[]): Color4 {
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
        return (syncBridgeCall(this.configuration, 'Color.fromSpace', ColorFromSpaceRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`repeat`, `space`).
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static async gradient(stops: ColorStop[], t: number, options?: Omit<ColorGradientOptions, 'stops' | 't'>): Promise<Color4>;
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
    static async gradient(...args: unknown[]): Promise<Color4> {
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
        return (await new ColorAPI(this.configuration).gradient(options)).value;
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * Synchronous variant of `gradient`.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static gradientSync(stops: ColorStop[], t: number): Color4;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * Synchronous variant of `gradient`.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     * @param options The remaining options (`repeat`, `space`).
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static gradientSync(stops: ColorStop[], t: number, options?: Omit<ColorGradientOptions, 'stops' | 't'>): Color4;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * Synchronous variant of `gradient`.
     *
     * @param options Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static gradientSync(options: ColorGradientOptions): Color4;
    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * Synchronous variant of `gradient`.
     *
     * @param options Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @returns The color sampled from the gradient at the requested time
     */
    static gradientSync(...args: unknown[]): Color4 {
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
        return (syncBridgeCall(this.configuration, 'Color.gradient', ColorGradientRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`count`, `end`, `repeat`, `space`, `start`).
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static async gradientChannel(stops: ColorStop[], options?: Omit<ColorGradientChannelOptions, 'stops'>): Promise<Channel2d>;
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
    static async gradientChannel(...args: unknown[]): Promise<Channel2d> {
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
        return (await new ColorAPI(this.configuration).gradientChannel(options)).value;
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * Synchronous variant of `gradientChannel`.
     *
     * @param stops The gradient stops.
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static gradientChannelSync(stops: ColorStop[]): Channel2d;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * Synchronous variant of `gradientChannel`.
     *
     * @param stops The gradient stops.
     * @param options The remaining options (`count`, `end`, `repeat`, `space`, `start`).
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static gradientChannelSync(stops: ColorStop[], options?: Omit<ColorGradientChannelOptions, 'stops'>): Channel2d;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * Synchronous variant of `gradientChannel`.
     *
     * @param options Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static gradientChannelSync(options: ColorGradientChannelOptions): Channel2d;
    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * Synchronous variant of `gradientChannel`.
     *
     * @param options Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @returns The color channel sampled from the gradient over the requested range
     */
    static gradientChannelSync(...args: unknown[]): Channel2d {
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
        return (syncBridgeCall(this.configuration, 'Color.gradientChannel', ColorGradientChannelRequestToJSON(options), ChannelResultFromJSON)).value;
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
    static async grayscale(...args: unknown[]): Promise<Color4> {
        const options: ColorGrayscaleOptions =
            args.length === 1 && isColorGrayscaleOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorGrayscaleOptions)
            : (() => {
                  throw new TypeError(`grayscale: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).grayscale(options)).value;
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * Synchronous variant of `grayscale`.
     *
     * @param color The input color.
     *
     * @returns The color with HSL saturation removed
     */
    static grayscaleSync(color: Color4): Color4;
    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * Synchronous variant of `grayscale`.
     *
     * @param options Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @returns The color with HSL saturation removed
     */
    static grayscaleSync(options: ColorGrayscaleOptions): Color4;
    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * Synchronous variant of `grayscale`.
     *
     * @param options Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @returns The color with HSL saturation removed
     */
    static grayscaleSync(...args: unknown[]): Color4 {
        const options: ColorGrayscaleOptions =
            args.length === 1 && isColorGrayscaleOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorGrayscaleOptions)
            : (() => {
                  throw new TypeError(`grayscale: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.grayscale', ColorGrayscaleRequestToJSON(options), ColorResultFromJSON)).value;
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
    static async invert(...args: unknown[]): Promise<Color4> {
        const options: ColorInvertOptions =
            args.length === 1 && isColorInvertOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorInvertOptions)
            : (() => {
                  throw new TypeError(`invert: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).invert(options)).value;
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * Synchronous variant of `invert`.
     *
     * @param color The input color.
     *
     * @returns The color with RGB channels inverted
     */
    static invertSync(color: Color4): Color4;
    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * Synchronous variant of `invert`.
     *
     * @param options Invert RGB channels while keeping alpha unchanged.
     *
     * @returns The color with RGB channels inverted
     */
    static invertSync(options: ColorInvertOptions): Color4;
    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * Synchronous variant of `invert`.
     *
     * @param options Invert RGB channels while keeping alpha unchanged.
     *
     * @returns The color with RGB channels inverted
     */
    static invertSync(...args: unknown[]): Color4 {
        const options: ColorInvertOptions =
            args.length === 1 && isColorInvertOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorInvertOptions)
            : (() => {
                  throw new TypeError(`invert: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.invert', ColorInvertRequestToJSON(options), ColorResultFromJSON)).value;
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
    static async lerp(a: Color4, b: Color4, t: number): Promise<Color4>;
    /**
     * Linearly interpolate between two colors.
     *
     * @param options Linearly interpolate between two colors.
     *
     * @returns Linearly interpolate between two colors.
     */
    static async lerp(options: ColorLerpOptions): Promise<Color4>;
    /**
     * Linearly interpolate between two colors.
     *
     * @param options Linearly interpolate between two colors.
     *
     * @returns Linearly interpolate between two colors.
     */
    static async lerp(...args: unknown[]): Promise<Color4> {
        const options: ColorLerpOptions =
            args.length === 1 && isColorLerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as ColorLerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).lerp(options)).value;
    }

    /**
     * Linearly interpolate between two colors.
     *
     * Synchronous variant of `lerp`.
     *
     * @param a The color at `t = 0`.
     * @param b The color at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Linearly interpolate between two colors.
     */
    static lerpSync(a: Color4, b: Color4, t: number): Color4;
    /**
     * Linearly interpolate between two colors.
     *
     * Synchronous variant of `lerp`.
     *
     * @param options Linearly interpolate between two colors.
     *
     * @returns Linearly interpolate between two colors.
     */
    static lerpSync(options: ColorLerpOptions): Color4;
    /**
     * Linearly interpolate between two colors.
     *
     * Synchronous variant of `lerp`.
     *
     * @param options Linearly interpolate between two colors.
     *
     * @returns Linearly interpolate between two colors.
     */
    static lerpSync(...args: unknown[]): Color4 {
        const options: ColorLerpOptions =
            args.length === 1 && isColorLerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as ColorLerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.lerp', ColorLerpRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL lightness raised
     */
    static async lighten(color: Color4, amount: number): Promise<Color4>;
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
    static async lighten(...args: unknown[]): Promise<Color4> {
        const options: ColorLightenOptions =
            args.length === 1 && isColorLightenOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorLightenOptions)
            : (() => {
                  throw new TypeError(`lighten: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).lighten(options)).value;
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * Synchronous variant of `lighten`.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL lightness raised
     */
    static lightenSync(color: Color4, amount: number): Color4;
    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * Synchronous variant of `lighten`.
     *
     * @param options Raise a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness raised
     */
    static lightenSync(options: ColorLightenOptions): Color4;
    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * Synchronous variant of `lighten`.
     *
     * @param options Raise a color's HSL lightness by the given amount.
     *
     * @returns The color with its HSL lightness raised
     */
    static lightenSync(...args: unknown[]): Color4 {
        const options: ColorLightenOptions =
            args.length === 1 && isColorLightenOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorLightenOptions)
            : (() => {
                  throw new TypeError(`lighten: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.lighten', ColorLightenRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`space`, `weight`).
     *
     * @returns The blended color
     */
    static async mix(color: Color4, other: Color4, options?: Omit<ColorMixOptions, 'color' | 'other'>): Promise<Color4>;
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
    static async mix(...args: unknown[]): Promise<Color4> {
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
        return (await new ColorAPI(this.configuration).mix(options)).value;
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * Synchronous variant of `mix`.
     *
     * @param color The input color.
     * @param other The second color.
     *
     * @returns The blended color
     */
    static mixSync(color: Color4, other: Color4): Color4;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * Synchronous variant of `mix`.
     *
     * @param color The input color.
     * @param other The second color.
     * @param options The remaining options (`space`, `weight`).
     *
     * @returns The blended color
     */
    static mixSync(color: Color4, other: Color4, options?: Omit<ColorMixOptions, 'color' | 'other'>): Color4;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * Synchronous variant of `mix`.
     *
     * @param options Blend two colors using a weighted mix that accounts for alpha.
     *
     * @returns The blended color
     */
    static mixSync(options: ColorMixOptions): Color4;
    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * Synchronous variant of `mix`.
     *
     * @param options Blend two colors using a weighted mix that accounts for alpha.
     *
     * @returns The blended color
     */
    static mixSync(...args: unknown[]): Color4 {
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
        return (syncBridgeCall(this.configuration, 'Color.mix', ColorMixRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @param color The input color.
     * @param factor The RGB multiplier.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static async multiplyRgb(color: Color4, factor: number): Promise<Color4>;
    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @param options Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static async multiplyRgb(options: ColorMultiplyRgbOptions): Promise<Color4>;
    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @param options Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static async multiplyRgb(...args: unknown[]): Promise<Color4> {
        const options: ColorMultiplyRgbOptions =
            args.length === 1 && isColorMultiplyRgbOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], factor: args[1] } as ColorMultiplyRgbOptions)
            : (() => {
                  throw new TypeError(`multiplyRgb: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).multiplyRgb(options)).value;
    }

    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * Synchronous variant of `multiplyRgb`.
     *
     * @param color The input color.
     * @param factor The RGB multiplier.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static multiplyRgbSync(color: Color4, factor: number): Color4;
    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * Synchronous variant of `multiplyRgb`.
     *
     * @param options Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static multiplyRgbSync(options: ColorMultiplyRgbOptions): Color4;
    /**
     * Multiply a color RGB channels by a factor, preserving alpha.
     *
     * Synchronous variant of `multiplyRgb`.
     *
     * @param options Multiply a color RGB channels by a factor, preserving alpha.
     *
     * @returns Multiply a color RGB channels by a factor, preserving alpha.
     */
    static multiplyRgbSync(...args: unknown[]): Color4 {
        const options: ColorMultiplyRgbOptions =
            args.length === 1 && isColorMultiplyRgbOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], factor: args[1] } as ColorMultiplyRgbOptions)
            : (() => {
                  throw new TypeError(`multiplyRgb: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.multiplyRgb', ColorMultiplyRgbRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Return a named color from the OpenTK palette.
     *
     * @param name The palette color name.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static async named(name: ColorName): Promise<Color4>;
    /**
     * Return a named color from the OpenTK palette.
     *
     * @param options Return a named color from the OpenTK palette.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static async named(options: ColorNamedOptions): Promise<Color4>;
    /**
     * Return a named color from the OpenTK palette.
     *
     * @param options Return a named color from the OpenTK palette.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static async named(...args: unknown[]): Promise<Color4> {
        const options: ColorNamedOptions =
            args.length === 1 && isColorNamedOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as ColorNamedOptions)
            : (() => {
                  throw new TypeError(`named: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).named(options)).value;
    }

    /**
     * Return a named color from the OpenTK palette.
     *
     * Synchronous variant of `named`.
     *
     * @param name The palette color name.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static namedSync(name: ColorName): Color4;
    /**
     * Return a named color from the OpenTK palette.
     *
     * Synchronous variant of `named`.
     *
     * @param options Return a named color from the OpenTK palette.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static namedSync(options: ColorNamedOptions): Color4;
    /**
     * Return a named color from the OpenTK palette.
     *
     * Synchronous variant of `named`.
     *
     * @param options Return a named color from the OpenTK palette.
     *
     * @returns Return a named color from the OpenTK palette.
     */
    static namedSync(...args: unknown[]): Color4 {
        const options: ColorNamedOptions =
            args.length === 1 && isColorNamedOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as ColorNamedOptions)
            : (() => {
                  throw new TypeError(`named: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.named', ColorNamedRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`space`).
     *
     * @returns The color with the component delta applied
     */
    static async offset(color: Color4, delta: Vector4, options?: Omit<ColorOffsetOptions, 'color' | 'delta'>): Promise<Color4>;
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
    static async offset(...args: unknown[]): Promise<Color4> {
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
        return (await new ColorAPI(this.configuration).offset(options)).value;
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * Synchronous variant of `offset`.
     *
     * @param color The input color.
     * @param delta The per-component delta.
     *
     * @returns The color with the component delta applied
     */
    static offsetSync(color: Color4, delta: Vector4): Color4;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * Synchronous variant of `offset`.
     *
     * @param color The input color.
     * @param delta The per-component delta.
     * @param options The remaining options (`space`).
     *
     * @returns The color with the component delta applied
     */
    static offsetSync(color: Color4, delta: Vector4, options?: Omit<ColorOffsetOptions, 'color' | 'delta'>): Color4;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * Synchronous variant of `offset`.
     *
     * @param options Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @returns The color with the component delta applied
     */
    static offsetSync(options: ColorOffsetOptions): Color4;
    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * Synchronous variant of `offset`.
     *
     * @param options Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @returns The color with the component delta applied
     */
    static offsetSync(...args: unknown[]): Color4 {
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
        return (syncBridgeCall(this.configuration, 'Color.offset', ColorOffsetRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`space`).
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static async offsetChannel(channel: Channel2d, delta: Vector4, options?: Omit<ColorOffsetChannelOptions, 'channel' | 'delta'>): Promise<Channel2d>;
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
    static async offsetChannel(...args: unknown[]): Promise<Channel2d> {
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
        return (await new ColorAPI(this.configuration).offsetChannel(options)).value;
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * Synchronous variant of `offsetChannel`.
     *
     * @param channel The color keyframe channel.
     * @param delta The per-component delta.
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static offsetChannelSync(channel: Channel2d, delta: Vector4): Channel2d;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * Synchronous variant of `offsetChannel`.
     *
     * @param channel The color keyframe channel.
     * @param delta The per-component delta.
     * @param options The remaining options (`space`).
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static offsetChannelSync(channel: Channel2d, delta: Vector4, options?: Omit<ColorOffsetChannelOptions, 'channel' | 'delta'>): Channel2d;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * Synchronous variant of `offsetChannel`.
     *
     * @param options Offset every keyframe in a color channel by a per-component delta.
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static offsetChannelSync(options: ColorOffsetChannelOptions): Channel2d;
    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * Synchronous variant of `offsetChannel`.
     *
     * @param options Offset every keyframe in a color channel by a per-component delta.
     *
     * @returns The color channel with the delta applied to every keyframe
     */
    static offsetChannelSync(...args: unknown[]): Channel2d {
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
        return (syncBridgeCall(this.configuration, 'Color.offsetChannel', ColorOffsetChannelRequestToJSON(options), ChannelResultFromJSON)).value;
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with increased alpha
     */
    static async opacify(color: Color4, amount: number): Promise<Color4>;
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
    static async opacify(...args: unknown[]): Promise<Color4> {
        const options: ColorOpacifyOptions =
            args.length === 1 && isColorOpacifyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorOpacifyOptions)
            : (() => {
                  throw new TypeError(`opacify: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).opacify(options)).value;
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * Synchronous variant of `opacify`.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with increased alpha
     */
    static opacifySync(color: Color4, amount: number): Color4;
    /**
     * Increase a color's alpha channel by the given amount.
     *
     * Synchronous variant of `opacify`.
     *
     * @param options Increase a color's alpha channel by the given amount.
     *
     * @returns The color with increased alpha
     */
    static opacifySync(options: ColorOpacifyOptions): Color4;
    /**
     * Increase a color's alpha channel by the given amount.
     *
     * Synchronous variant of `opacify`.
     *
     * @param options Increase a color's alpha channel by the given amount.
     *
     * @returns The color with increased alpha
     */
    static opacifySync(...args: unknown[]): Color4 {
        const options: ColorOpacifyOptions =
            args.length === 1 && isColorOpacifyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorOpacifyOptions)
            : (() => {
                  throw new TypeError(`opacify: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.opacify', ColorOpacifyRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`max`, `min`, `seed`, `space`).
     *
     * @returns The color with seeded jitter applied
     */
    static async randomize(color: Color4, options?: Omit<ColorRandomizeOptions, 'color'>): Promise<Color4>;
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
    static async randomize(...args: unknown[]): Promise<Color4> {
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
        return (await new ColorAPI(this.configuration).randomize(options)).value;
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * Synchronous variant of `randomize`.
     *
     * @param color The input color.
     *
     * @returns The color with seeded jitter applied
     */
    static randomizeSync(color: Color4): Color4;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * Synchronous variant of `randomize`.
     *
     * @param color The input color.
     * @param options The remaining options (`max`, `min`, `seed`, `space`).
     *
     * @returns The color with seeded jitter applied
     */
    static randomizeSync(color: Color4, options?: Omit<ColorRandomizeOptions, 'color'>): Color4;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * Synchronous variant of `randomize`.
     *
     * @param options Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @returns The color with seeded jitter applied
     */
    static randomizeSync(options: ColorRandomizeOptions): Color4;
    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * Synchronous variant of `randomize`.
     *
     * @param options Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @returns The color with seeded jitter applied
     */
    static randomizeSync(...args: unknown[]): Color4 {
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
        return (syncBridgeCall(this.configuration, 'Color.randomize', ColorRandomizeRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`max`, `min`, `seed`, `space`).
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static async randomizeChannel(channel: Channel2d, options?: Omit<ColorRandomizeChannelOptions, 'channel'>): Promise<Channel2d>;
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
    static async randomizeChannel(...args: unknown[]): Promise<Channel2d> {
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
        return (await new ColorAPI(this.configuration).randomizeChannel(options)).value;
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * Synchronous variant of `randomizeChannel`.
     *
     * @param channel The color keyframe channel.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static randomizeChannelSync(channel: Channel2d): Channel2d;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * Synchronous variant of `randomizeChannel`.
     *
     * @param channel The color keyframe channel.
     * @param options The remaining options (`max`, `min`, `seed`, `space`).
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static randomizeChannelSync(channel: Channel2d, options?: Omit<ColorRandomizeChannelOptions, 'channel'>): Channel2d;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * Synchronous variant of `randomizeChannel`.
     *
     * @param options Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static randomizeChannelSync(options: ColorRandomizeChannelOptions): Channel2d;
    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * Synchronous variant of `randomizeChannel`.
     *
     * @param options Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @returns The color channel with seeded jitter applied to every keyframe
     */
    static randomizeChannelSync(...args: unknown[]): Channel2d {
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
        return (syncBridgeCall(this.configuration, 'Color.randomizeChannel', ColorRandomizeChannelRequestToJSON(options), ChannelResultFromJSON)).value;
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
    static async rotateHue(...args: unknown[]): Promise<Color4> {
        const options: ColorRotateHueOptions =
            args.length === 1 && isColorRotateHueOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], degrees: args[1] } as ColorRotateHueOptions)
            : (() => {
                  throw new TypeError(`rotateHue: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).rotateHue(options)).value;
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * Synchronous variant of `rotateHue`.
     *
     * @param color The input color.
     * @param degrees The hue rotation in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static rotateHueSync(color: Color4, degrees: number): Color4;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * Synchronous variant of `rotateHue`.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static rotateHueSync(options: ColorRotateHueOptions): Color4;
    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * Synchronous variant of `rotateHue`.
     *
     * @param options Rotate a color's HSL hue by the given angle in degrees.
     *
     * @returns The color with its HSL hue rotated
     */
    static rotateHueSync(...args: unknown[]): Color4 {
        const options: ColorRotateHueOptions =
            args.length === 1 && isColorRotateHueOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], degrees: args[1] } as ColorRotateHueOptions)
            : (() => {
                  throw new TypeError(`rotateHue: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.rotateHue', ColorRotateHueRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL saturation raised
     */
    static async saturate(color: Color4, amount: number): Promise<Color4>;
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
    static async saturate(...args: unknown[]): Promise<Color4> {
        const options: ColorSaturateOptions =
            args.length === 1 && isColorSaturateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorSaturateOptions)
            : (() => {
                  throw new TypeError(`saturate: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).saturate(options)).value;
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * Synchronous variant of `saturate`.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with its HSL saturation raised
     */
    static saturateSync(color: Color4, amount: number): Color4;
    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * Synchronous variant of `saturate`.
     *
     * @param options Raise a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation raised
     */
    static saturateSync(options: ColorSaturateOptions): Color4;
    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * Synchronous variant of `saturate`.
     *
     * @param options Raise a color's HSL saturation by the given amount.
     *
     * @returns The color with its HSL saturation raised
     */
    static saturateSync(...args: unknown[]): Color4 {
        const options: ColorSaturateOptions =
            args.length === 1 && isColorSaturateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorSaturateOptions)
            : (() => {
                  throw new TypeError(`saturate: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.saturate', ColorSaturateRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`space`).
     *
     * @returns The color with the component factors applied
     */
    static async scale(color: Color4, factor: Vector4, options?: Omit<ColorScaleOptions, 'color' | 'factor'>): Promise<Color4>;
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
    static async scale(...args: unknown[]): Promise<Color4> {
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
        return (await new ColorAPI(this.configuration).scale(options)).value;
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * Synchronous variant of `scale`.
     *
     * @param color The input color.
     * @param factor The per-component factor.
     *
     * @returns The color with the component factors applied
     */
    static scaleSync(color: Color4, factor: Vector4): Color4;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * Synchronous variant of `scale`.
     *
     * @param color The input color.
     * @param factor The per-component factor.
     * @param options The remaining options (`space`).
     *
     * @returns The color with the component factors applied
     */
    static scaleSync(color: Color4, factor: Vector4, options?: Omit<ColorScaleOptions, 'color' | 'factor'>): Color4;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @returns The color with the component factors applied
     */
    static scaleSync(options: ColorScaleOptions): Color4;
    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @returns The color with the component factors applied
     */
    static scaleSync(...args: unknown[]): Color4 {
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
        return (syncBridgeCall(this.configuration, 'Color.scale', ColorScaleRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`space`).
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static async scaleChannel(channel: Channel2d, factor: Vector4, options?: Omit<ColorScaleChannelOptions, 'channel' | 'factor'>): Promise<Channel2d>;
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
    static async scaleChannel(...args: unknown[]): Promise<Channel2d> {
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
        return (await new ColorAPI(this.configuration).scaleChannel(options)).value;
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * Synchronous variant of `scaleChannel`.
     *
     * @param channel The color keyframe channel.
     * @param factor The per-component factor.
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static scaleChannelSync(channel: Channel2d, factor: Vector4): Channel2d;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * Synchronous variant of `scaleChannel`.
     *
     * @param channel The color keyframe channel.
     * @param factor The per-component factor.
     * @param options The remaining options (`space`).
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static scaleChannelSync(channel: Channel2d, factor: Vector4, options?: Omit<ColorScaleChannelOptions, 'channel' | 'factor'>): Channel2d;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * Synchronous variant of `scaleChannel`.
     *
     * @param options Multiply every keyframe of a color channel by a per-component factor.
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static scaleChannelSync(options: ColorScaleChannelOptions): Channel2d;
    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * Synchronous variant of `scaleChannel`.
     *
     * @param options Multiply every keyframe of a color channel by a per-component factor.
     *
     * @returns The color channel with the factors applied to every keyframe
     */
    static scaleChannelSync(...args: unknown[]): Channel2d {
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
        return (syncBridgeCall(this.configuration, 'Color.scaleChannel', ColorScaleChannelRequestToJSON(options), ChannelResultFromJSON)).value;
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
     * @param options The remaining options (`space`).
     *
     * @returns The color with the selected component replaced
     */
    static async setComponent(color: Color4, component: number, value: number, options?: Omit<ColorSetComponentOptions, 'color' | 'component' | 'value'>): Promise<Color4>;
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
    static async setComponent(...args: unknown[]): Promise<Color4> {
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
        return (await new ColorAPI(this.configuration).setComponent(options)).value;
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * Synchronous variant of `setComponent`.
     *
     * @param color The input color.
     * @param component The component index.
     * @param value The new component value.
     *
     * @returns The color with the selected component replaced
     */
    static setComponentSync(color: Color4, component: number, value: number): Color4;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * Synchronous variant of `setComponent`.
     *
     * @param color The input color.
     * @param component The component index.
     * @param value The new component value.
     * @param options The remaining options (`space`).
     *
     * @returns The color with the selected component replaced
     */
    static setComponentSync(color: Color4, component: number, value: number, options?: Omit<ColorSetComponentOptions, 'color' | 'component' | 'value'>): Color4;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * Synchronous variant of `setComponent`.
     *
     * @param options Replace one component of a color in the chosen color space.
     *
     * @returns The color with the selected component replaced
     */
    static setComponentSync(options: ColorSetComponentOptions): Color4;
    /**
     * Replace one component of a color in the chosen color space.
     *
     * Synchronous variant of `setComponent`.
     *
     * @param options Replace one component of a color in the chosen color space.
     *
     * @returns The color with the selected component replaced
     */
    static setComponentSync(...args: unknown[]): Color4 {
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
        return (syncBridgeCall(this.configuration, 'Color.setComponent', ColorSetComponentRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`space`, `weight`).
     *
     * @returns The color mixed toward black
     */
    static async shade(color: Color4, options?: Omit<ColorShadeOptions, 'color'>): Promise<Color4>;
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
    static async shade(...args: unknown[]): Promise<Color4> {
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
        return (await new ColorAPI(this.configuration).shade(options)).value;
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * Synchronous variant of `shade`.
     *
     * @param color The input color.
     *
     * @returns The color mixed toward black
     */
    static shadeSync(color: Color4): Color4;
    /**
     * Mix a color toward black by the given weight.
     *
     * Synchronous variant of `shade`.
     *
     * @param color The input color.
     * @param options The remaining options (`space`, `weight`).
     *
     * @returns The color mixed toward black
     */
    static shadeSync(color: Color4, options?: Omit<ColorShadeOptions, 'color'>): Color4;
    /**
     * Mix a color toward black by the given weight.
     *
     * Synchronous variant of `shade`.
     *
     * @param options Mix a color toward black by the given weight.
     *
     * @returns The color mixed toward black
     */
    static shadeSync(options: ColorShadeOptions): Color4;
    /**
     * Mix a color toward black by the given weight.
     *
     * Synchronous variant of `shade`.
     *
     * @param options Mix a color toward black by the given weight.
     *
     * @returns The color mixed toward black
     */
    static shadeSync(...args: unknown[]): Color4 {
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
        return (syncBridgeCall(this.configuration, 'Color.shade', ColorShadeRequestToJSON(options), ColorResultFromJSON)).value;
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
     * @param options The remaining options (`space`, `weight`).
     *
     * @returns The color mixed toward white
     */
    static async tint(color: Color4, options?: Omit<ColorTintOptions, 'color'>): Promise<Color4>;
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
    static async tint(...args: unknown[]): Promise<Color4> {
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
        return (await new ColorAPI(this.configuration).tint(options)).value;
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * Synchronous variant of `tint`.
     *
     * @param color The input color.
     *
     * @returns The color mixed toward white
     */
    static tintSync(color: Color4): Color4;
    /**
     * Mix a color toward white by the given weight.
     *
     * Synchronous variant of `tint`.
     *
     * @param color The input color.
     * @param options The remaining options (`space`, `weight`).
     *
     * @returns The color mixed toward white
     */
    static tintSync(color: Color4, options?: Omit<ColorTintOptions, 'color'>): Color4;
    /**
     * Mix a color toward white by the given weight.
     *
     * Synchronous variant of `tint`.
     *
     * @param options Mix a color toward white by the given weight.
     *
     * @returns The color mixed toward white
     */
    static tintSync(options: ColorTintOptions): Color4;
    /**
     * Mix a color toward white by the given weight.
     *
     * Synchronous variant of `tint`.
     *
     * @param options Mix a color toward white by the given weight.
     *
     * @returns The color mixed toward white
     */
    static tintSync(...args: unknown[]): Color4 {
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
        return (syncBridgeCall(this.configuration, 'Color.tint', ColorTintRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @param color The input color.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static async toHsl(color: Color4): Promise<Vector4>;
    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @param options Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static async toHsl(options: ColorToHslOptions): Promise<Vector4>;
    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @param options Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static async toHsl(...args: unknown[]): Promise<Vector4> {
        const options: ColorToHslOptions =
            args.length === 1 && isColorToHslOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorToHslOptions)
            : (() => {
                  throw new TypeError(`toHsl: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).toHsl(options)).value;
    }

    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * Synchronous variant of `toHsl`.
     *
     * @param color The input color.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static toHslSync(color: Color4): Vector4;
    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * Synchronous variant of `toHsl`.
     *
     * @param options Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static toHslSync(options: ColorToHslOptions): Vector4;
    /**
     * Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * Synchronous variant of `toHsl`.
     *
     * @param options Convert a color to its HSL vector `[h, s, l, a]`.
     *
     * @returns Convert a color to its HSL vector `[h, s, l, a]`.
     */
    static toHslSync(...args: unknown[]): Vector4 {
        const options: ColorToHslOptions =
            args.length === 1 && isColorToHslOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorToHslOptions)
            : (() => {
                  throw new TypeError(`toHsl: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.toHsl', ColorToHslRequestToJSON(options), Vector4ResultFromJSON)).value;
    }

    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * @param color The input color.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static async toRgba8(color: Color4): Promise<RgbaColor>;
    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * @param options Convert a color to 8-bit RGBA channels.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static async toRgba8(options: ColorToRgba8Options): Promise<RgbaColor>;
    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * @param options Convert a color to 8-bit RGBA channels.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static async toRgba8(...args: unknown[]): Promise<RgbaColor> {
        const options: ColorToRgba8Options =
            args.length === 1 && isColorToRgba8Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorToRgba8Options)
            : (() => {
                  throw new TypeError(`toRgba8: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).toRgba8(options)).value;
    }

    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * Synchronous variant of `toRgba8`.
     *
     * @param color The input color.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static toRgba8Sync(color: Color4): RgbaColor;
    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * Synchronous variant of `toRgba8`.
     *
     * @param options Convert a color to 8-bit RGBA channels.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static toRgba8Sync(options: ColorToRgba8Options): RgbaColor;
    /**
     * Convert a color to 8-bit RGBA channels.
     *
     * Synchronous variant of `toRgba8`.
     *
     * @param options Convert a color to 8-bit RGBA channels.
     *
     * @returns Convert a color to 8-bit RGBA channels.
     */
    static toRgba8Sync(...args: unknown[]): RgbaColor {
        const options: ColorToRgba8Options =
            args.length === 1 && isColorToRgba8Options(args[0])
            ? args[0]
            : args.length === 1
            ? ({ color: args[0] } as ColorToRgba8Options)
            : (() => {
                  throw new TypeError(`toRgba8: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.toRgba8', ColorToRgba8RequestToJSON(options), RgbaColorResultFromJSON)).value;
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
     * @param options The remaining options (`space`).
     *
     * @returns The color components in the requested color space
     */
    static async toSpace(color: Color4, options?: Omit<ColorToSpaceOptions, 'color'>): Promise<number[]>;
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
    static async toSpace(...args: unknown[]): Promise<number[]> {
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
        return (await new ColorAPI(this.configuration).toSpace(options)).value;
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * Synchronous variant of `toSpace`.
     *
     * @param color The input color.
     *
     * @returns The color components in the requested color space
     */
    static toSpaceSync(color: Color4): number[];
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * Synchronous variant of `toSpace`.
     *
     * @param color The input color.
     * @param options The remaining options (`space`).
     *
     * @returns The color components in the requested color space
     */
    static toSpaceSync(color: Color4, options?: Omit<ColorToSpaceOptions, 'color'>): number[];
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * Synchronous variant of `toSpace`.
     *
     * @param options Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @returns The color components in the requested color space
     */
    static toSpaceSync(options: ColorToSpaceOptions): number[];
    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * Synchronous variant of `toSpace`.
     *
     * @param options Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @returns The color components in the requested color space
     */
    static toSpaceSync(...args: unknown[]): number[] {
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
        return (syncBridgeCall(this.configuration, 'Color.toSpace', ColorToSpaceRequestToJSON(options), NumberListResultFromJSON)).value;
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with decreased alpha
     */
    static async transparentize(color: Color4, amount: number): Promise<Color4>;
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
    static async transparentize(...args: unknown[]): Promise<Color4> {
        const options: ColorTransparentizeOptions =
            args.length === 1 && isColorTransparentizeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorTransparentizeOptions)
            : (() => {
                  throw new TypeError(`transparentize: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).transparentize(options)).value;
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * Synchronous variant of `transparentize`.
     *
     * @param color The input color.
     * @param amount The operation amount.
     *
     * @returns The color with decreased alpha
     */
    static transparentizeSync(color: Color4, amount: number): Color4;
    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * Synchronous variant of `transparentize`.
     *
     * @param options Decrease a color's alpha channel by the given amount.
     *
     * @returns The color with decreased alpha
     */
    static transparentizeSync(options: ColorTransparentizeOptions): Color4;
    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * Synchronous variant of `transparentize`.
     *
     * @param options Decrease a color's alpha channel by the given amount.
     *
     * @returns The color with decreased alpha
     */
    static transparentizeSync(...args: unknown[]): Color4 {
        const options: ColorTransparentizeOptions =
            args.length === 1 && isColorTransparentizeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], amount: args[1] } as ColorTransparentizeOptions)
            : (() => {
                  throw new TypeError(`transparentize: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.transparentize', ColorTransparentizeRequestToJSON(options), ColorResultFromJSON)).value;
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param color The input color.
     * @param alpha The target alpha.
     *
     * @returns The color with alpha set to the requested value
     */
    static async withAlpha(color: Color4, alpha: number): Promise<Color4>;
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
    static async withAlpha(...args: unknown[]): Promise<Color4> {
        const options: ColorWithAlphaOptions =
            args.length === 1 && isColorWithAlphaOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], alpha: args[1] } as ColorWithAlphaOptions)
            : (() => {
                  throw new TypeError(`withAlpha: unsupported arguments`);
              })();
        return (await new ColorAPI(this.configuration).withAlpha(options)).value;
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * Synchronous variant of `withAlpha`.
     *
     * @param color The input color.
     * @param alpha The target alpha.
     *
     * @returns The color with alpha set to the requested value
     */
    static withAlphaSync(color: Color4, alpha: number): Color4;
    /**
     * Return a color with its alpha channel set to the given value.
     *
     * Synchronous variant of `withAlpha`.
     *
     * @param options Return a color with its alpha channel set to the given value.
     *
     * @returns The color with alpha set to the requested value
     */
    static withAlphaSync(options: ColorWithAlphaOptions): Color4;
    /**
     * Return a color with its alpha channel set to the given value.
     *
     * Synchronous variant of `withAlpha`.
     *
     * @param options Return a color with its alpha channel set to the given value.
     *
     * @returns The color with alpha set to the requested value
     */
    static withAlphaSync(...args: unknown[]): Color4 {
        const options: ColorWithAlphaOptions =
            args.length === 1 && isColorWithAlphaOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ color: args[0], alpha: args[1] } as ColorWithAlphaOptions)
            : (() => {
                  throw new TypeError(`withAlpha: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Color.withAlpha', ColorWithAlphaRequestToJSON(options), ColorResultFromJSON)).value;
    }
}
