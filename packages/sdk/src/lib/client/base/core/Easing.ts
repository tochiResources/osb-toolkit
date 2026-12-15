import type { Configuration } from '../../../runtime';
import type { EasingAPI } from '../../../api/EasingAPI';
import type { EasingSegmentInput } from '../../../models/EasingSegmentInput';
import type { EasingAmplifyBezierOptions, EasingAmplifyEasingOptions, EasingBezierValueOptions, EasingBlendEasingOptions, EasingComposeEasingOptions, EasingMirrorEasingOptions, EasingPingPongEasingOptions, EasingRemapEasingOptions, EasingRepeatEasingOptions, EasingReverseEasingOptions, EasingSampleBezierOptions, EasingSampleEasingOptions, EasingStaggerEasingOptions, EasingStretchEasingOptions, HelperOptions } from '../../options';
import { isEasingAmplifyBezierOptions, isEasingBezierValueOptions, isEasingRemapEasingOptions, isEasingSampleBezierOptions, isEasingStaggerEasingOptions, isHelperOptions } from '../../options';

/**
 * The stateless osbClient `Easing` base client.
 */
export class Easing {
    /** The stateless native bridge configuration resolved by the `Easing` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Easing` must be bound to a stateless native bridge.');
    }

    /** The generated `Easing` API client bound to the stateless native bridge. */
    protected static get api(): EasingAPI {
        throw new Error('osbClient `Easing` must be bound to a stateless native bridge.');
    }

    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param t The normalized time.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @returns The amplified cubic-bezier easing value at `t`
     */
    static async amplifyBezier(t: number, x1: number, x2: number, y1: number, y2: number): Promise<number>;
    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param t The normalized time.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param amount The amplification amount (default `2`).
     *
     * @returns The amplified cubic-bezier easing value at `t`
     */
    static async amplifyBezier(t: number, x1: number, x2: number, y1: number, y2: number, amount: number | null): Promise<number>;
    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param options Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @returns The amplified cubic-bezier easing value at `t`
     */
    static async amplifyBezier(options: EasingAmplifyBezierOptions): Promise<number>;
    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param options Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @returns The amplified cubic-bezier easing value at `t`
     */
    static async amplifyBezier(optionsOrT?: EasingAmplifyBezierOptions | number, x1?: number, x2?: number, y1?: number, y2?: number, amount?: number | null): Promise<number> {
        const options: EasingAmplifyBezierOptions = isEasingAmplifyBezierOptions(optionsOrT)
            ? optionsOrT
            : ({ t: optionsOrT, x1: x1, x2: x2, y1: y1, y2: y2, amount: amount } as EasingAmplifyBezierOptions);
        return (await this.api.amplifyBezier(options)).value;
    }

    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @returns The amplified easing value
     */
    static async amplifyEasing(options: EasingAmplifyEasingOptions): Promise<number> {
        return (await this.api.amplifyEasing(options)).value;
    }

    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @param t The normalized time.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @returns The cubic-bezier easing value at `t`
     */
    static async bezierValue(t: number, x1: number, x2: number, y1: number, y2: number): Promise<number>;
    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @param options Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @returns The cubic-bezier easing value at `t`
     */
    static async bezierValue(options: EasingBezierValueOptions): Promise<number>;
    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @param options Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @returns The cubic-bezier easing value at `t`
     */
    static async bezierValue(optionsOrT?: EasingBezierValueOptions | number, x1?: number, x2?: number, y1?: number, y2?: number): Promise<number> {
        const options: EasingBezierValueOptions = isEasingBezierValueOptions(optionsOrT)
            ? optionsOrT
            : ({ t: optionsOrT, x1: x1, x2: x2, y1: y1, y2: y2 } as EasingBezierValueOptions);
        return (await this.api.bezierValue(options)).value;
    }

    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @returns The blended easing value
     */
    static async blendEasing(options: EasingBlendEasingOptions): Promise<number> {
        return (await this.api.blendEasing(options)).value;
    }

    /**
     * Dispatch a raw easing helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
     */
    static async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw easing helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
     */
    static async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw easing helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
     */
    static async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw easing helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
     */
    static async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * @returns The composed easing value
     */
    static async composeEasing(options: EasingComposeEasingOptions): Promise<number> {
        return (await this.api.composeEasing(options)).value;
    }

    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @returns The mirrored easing value
     */
    static async mirrorEasing(options: EasingMirrorEasingOptions): Promise<number> {
        return (await this.api.mirrorEasing(options)).value;
    }

    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @returns The ping-ponged easing value
     */
    static async pingPongEasing(options: EasingPingPongEasingOptions): Promise<number> {
        return (await this.api.pingPongEasing(options)).value;
    }

    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @param segments The piecewise remap segments.
     * @param t The normalized time.
     *
     * @returns The remapped easing value
     */
    static async remapEasing(segments: EasingSegmentInput[], t: number): Promise<number>;
    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @param options Evaluate a piecewise easing remap defined by segments.
     *
     * @returns The remapped easing value
     */
    static async remapEasing(options: EasingRemapEasingOptions): Promise<number>;
    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @param options Evaluate a piecewise easing remap defined by segments.
     *
     * @returns The remapped easing value
     */
    static async remapEasing(optionsOrSegments?: EasingRemapEasingOptions | EasingSegmentInput[], t?: number): Promise<number> {
        const options: EasingRemapEasingOptions = isEasingRemapEasingOptions(optionsOrSegments)
            ? optionsOrSegments
            : ({ segments: optionsOrSegments, t: t } as EasingRemapEasingOptions);
        return (await this.api.remapEasing(options)).value;
    }

    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @returns The repeated easing value
     */
    static async repeatEasing(options: EasingRepeatEasingOptions): Promise<number> {
        return (await this.api.repeatEasing(options)).value;
    }

    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @returns The time-reversed easing value
     */
    static async reverseEasing(options: EasingReverseEasingOptions): Promise<number> {
        return (await this.api.reverseEasing(options)).value;
    }

    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static async sampleBezier(x1: number, x2: number, y1: number, y2: number): Promise<number[]>;
    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param count The sample count (default `8`).
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static async sampleBezier(x1: number, x2: number, y1: number, y2: number, count: number | null): Promise<number[]>;
    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param options Sample a cubic-bezier easing curve into a list of values.
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static async sampleBezier(options: EasingSampleBezierOptions): Promise<number[]>;
    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param options Sample a cubic-bezier easing curve into a list of values.
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static async sampleBezier(optionsOrX1?: EasingSampleBezierOptions | number, x2?: number, y1?: number, y2?: number, count?: number | null): Promise<number[]> {
        const options: EasingSampleBezierOptions = isEasingSampleBezierOptions(optionsOrX1)
            ? optionsOrX1
            : ({ x1: optionsOrX1, x2: x2, y1: y1, y2: y2, count: count } as EasingSampleBezierOptions);
        return (await this.api.sampleBezier(options)).value;
    }

    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @returns The evenly spaced easing samples
     */
    static async sampleEasing(options: EasingSampleEasingOptions): Promise<number[]> {
        return (await this.api.sampleEasing(options)).value;
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @param index The stagger index.
     * @param step The stagger step.
     *
     * @returns The stagger offset in milliseconds
     */
    static async staggerEasing(index: number, step: number): Promise<number>;
    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @returns The stagger offset in milliseconds
     */
    static async staggerEasing(options: EasingStaggerEasingOptions): Promise<number>;
    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @returns The stagger offset in milliseconds
     */
    static async staggerEasing(optionsOrIndex?: EasingStaggerEasingOptions | number, step?: number): Promise<number> {
        const options: EasingStaggerEasingOptions = isEasingStaggerEasingOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, step: step } as EasingStaggerEasingOptions);
        return (await this.api.staggerEasing(options)).value;
    }

    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @returns The eased value over the remapped subrange
     */
    static async stretchEasing(options: EasingStretchEasingOptions): Promise<number> {
        return (await this.api.stretchEasing(options)).value;
    }
}
