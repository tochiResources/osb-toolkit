import type { Color4, ColorSpace, ColorStop } from '../../generated';
import { callHelper } from './call';
import type { Channel } from './types';

/**
 * The color-space manipulation and CSS/Sass-style helpers: offset/scale/
 * randomize in any space (RGB/HSL/HSB/HWB), `lighten`/`darken`, `saturate`/
 * `desaturate`, `adjustHue`/`complement`, `grayscale`/`invert`, `mix`/`tint`/
 * `shade`, `opacify`/`transparentize`, and multi-stop gradients.
 */
export abstract class ColorHelpers {
    /**
     * Calls any color helper by name with a raw input object.
     */

    static call<T = unknown>(name: string, input?: unknown): T {
        return callHelper<T>(name, input);
    }

    /**
     * Converts a color into its `(x, y, z, w)` components in `space`.
     */

    static toSpace(c: Color4, space: ColorSpace = 'rgb'): number[] {
        return callHelper('color.toSpace', { color: c, space });
    }

    /**
     * Builds a color from `(x, y, z, w)` components in `space`.
     */

    static fromSpace(value: number[], space: ColorSpace = 'rgb'): Color4 {
        return callHelper('color.fromSpace', { value, space });
    }

    /**
     * Adds a per-component `delta` in `space`.
     */

    static offset(c: Color4, delta: number[], space?: ColorSpace): Color4;
    static offset(c: Color4, options: { space?: ColorSpace; delta: number[] }): Color4;
    static offset(
        c: Color4,
        optionsOrDelta: { space?: ColorSpace; delta: number[] } | number[],
        space?: ColorSpace
    ): Color4 {
        const options = Array.isArray(optionsOrDelta)
            ? { delta: optionsOrDelta, space }
            : optionsOrDelta;
        return callHelper('color.offset', { color: c, ...options });
    }

    /**
     * Multiplies each component by a per-component `factor` in `space`.
     */

    static scale(c: Color4, factor: number[], space?: ColorSpace): Color4;
    static scale(c: Color4, options: { space?: ColorSpace; factor: number[] }): Color4;
    static scale(
        c: Color4,
        optionsOrFactor: { space?: ColorSpace; factor: number[] } | number[],
        space?: ColorSpace
    ): Color4 {
        const options = Array.isArray(optionsOrFactor)
            ? { factor: optionsOrFactor, space }
            : optionsOrFactor;
        return callHelper('color.scale', { color: c, ...options });
    }

    /**
     * Jitters each component by a seeded per-component range in `space`.
     */

    static randomize(
        c: Color4,
        options: { space?: ColorSpace; seed?: number; min?: number[]; max?: number[] } = {}
    ): Color4 {
        return callHelper('color.randomize', { color: c, ...options });
    }

    /**
     * Applies a named CSS/Sass helper with extra options.
     */

    static apply(c: Color4, op: string, options: Record<string, unknown> = {}): Color4 {
        return callHelper('color.apply', { color: c, op, ...options });
    }

    static lighten(c: Color4, amount: number): Color4 {
        return callHelper('color.apply', { color: c, op: 'lighten', amount });
    }

    static darken(c: Color4, amount: number): Color4 {
        return callHelper('color.apply', { color: c, op: 'darken', amount });
    }

    static saturate(c: Color4, amount: number): Color4 {
        return callHelper('color.apply', { color: c, op: 'saturate', amount });
    }

    static desaturate(c: Color4, amount: number): Color4 {
        return callHelper('color.apply', { color: c, op: 'desaturate', amount });
    }

    static adjustHue(c: Color4, degrees: number): Color4 {
        return callHelper('color.apply', { color: c, op: 'adjustHue', degrees });
    }

    static complement(c: Color4): Color4 {
        return callHelper('color.apply', { color: c, op: 'complement' });
    }

    static grayscale(c: Color4): Color4 {
        return callHelper('color.apply', { color: c, op: 'grayscale' });
    }

    static invert(c: Color4): Color4 {
        return callHelper('color.apply', { color: c, op: 'invert' });
    }

    static mix(a: Color4, b: Color4, weight: number = 0.5): Color4 {
        return callHelper('color.apply', { color: a, op: 'mix', other: b, weight });
    }

    static tint(c: Color4, weight: number = 0.5): Color4 {
        return callHelper('color.apply', { color: c, op: 'tint', weight });
    }

    static shade(c: Color4, weight: number = 0.5): Color4 {
        return callHelper('color.apply', { color: c, op: 'shade', weight });
    }

    static opacify(c: Color4, amount: number): Color4 {
        return callHelper('color.apply', { color: c, op: 'opacify', amount });
    }

    static transparentize(c: Color4, amount: number): Color4 {
        return callHelper('color.apply', { color: c, op: 'transparentize', amount });
    }

    static withAlpha(c: Color4, alpha: number): Color4 {
        return callHelper('color.apply', { color: c, op: 'withAlpha', alpha });
    }

    /**
     * Samples a multi-stop gradient at `t` (`0..=1`).
     */

    static gradient(
        stops: ColorStop[],
        t: number,
        options: { space?: ColorSpace; repeat?: boolean } = {}
    ): Color4 {
        return callHelper('color.gradient', { stops, t, ...options });
    }

    /**
     * Builds a color channel by sampling a gradient `count` times over `[start, end]`.
     */

    static gradientChannel(
        stops: ColorStop[],
        options: {
            space?: ColorSpace;
            count?: number;
            start?: number;
            end?: number;
            repeat?: boolean;
        } = {}
    ): Channel {
        return callHelper('color.gradientChannel', { stops, ...options });
    }

    /**
     * Offsets a whole color channel in `space`.
     */

    static offsetChannel(channel: Channel, delta: number[], space?: ColorSpace): Channel;
    static offsetChannel(
        channel: Channel,
        options: { space?: ColorSpace; delta: number[] }
    ): Channel;
    static offsetChannel(
        channel: Channel,
        optionsOrDelta: { space?: ColorSpace; delta: number[] } | number[],
        space?: ColorSpace
    ): Channel {
        const options = Array.isArray(optionsOrDelta)
            ? { delta: optionsOrDelta, space }
            : optionsOrDelta;
        return callHelper('color.offsetChannel', { channel, ...options });
    }

    /**
     * Scales a whole color channel in `space`.
     */

    static scaleChannel(channel: Channel, factor: number[], space?: ColorSpace): Channel;
    static scaleChannel(
        channel: Channel,
        options: { space?: ColorSpace; factor: number[] }
    ): Channel;
    static scaleChannel(
        channel: Channel,
        optionsOrFactor: { space?: ColorSpace; factor: number[] } | number[],
        space?: ColorSpace
    ): Channel {
        const options = Array.isArray(optionsOrFactor)
            ? { factor: optionsOrFactor, space }
            : optionsOrFactor;
        return callHelper('color.scaleChannel', { channel, ...options });
    }

    /**
     * Randomizes a whole color channel in `space`.
     */

    static randomizeChannel(
        channel: Channel,
        options: { space?: ColorSpace; seed?: number; min?: number[]; max?: number[] } = {}
    ): Channel {
        return callHelper('color.randomizeChannel', { channel, ...options });
    }

    /**
     * Applies a named helper to every keyframe of a color channel.
     */

    static applyChannel(
        channel: Channel,
        op: string,
        options: Record<string, unknown> = {}
    ): Channel {
        return callHelper('color.applyChannel', { channel, op, ...options });
    }
}

/** Builds the color-space and CSS/Sass helper client. */
