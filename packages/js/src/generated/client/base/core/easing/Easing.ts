import type { Configuration } from '../../../../runtime';
import { EasingAPI } from '../../../../api/easing/EasingAPI';
import type { CubicBezierEasing } from '../../../../models/easing/CubicBezierEasing';
import type { Easing as EasingModel } from '../../../../models/easing/Easing';
import type { EasingSegment } from '../../../../models/easing/EasingSegment';
import type { ApplyEasingOptions, EasingAmplifyBezierOptions, EasingAmplifyEasingOptions, EasingBezierValueOptions, EasingBlendEasingOptions, EasingComposeEasingOptions, EasingMirrorEasingOptions, EasingPingPongEasingOptions, EasingRemapEasingOptions, EasingRepeatEasingOptions, EasingReverseEasingOptions, EasingSampleBezierOptions, EasingSampleEasingOptions, EasingStaggerEasingOptions, EasingStretchEasingOptions, EasingValueOptions, HelperOptions } from '../../../options';
import { isApplyEasingOptions, isEasingAmplifyBezierOptions, isEasingAmplifyEasingOptions, isEasingBezierValueOptions, isEasingBlendEasingOptions, isEasingComposeEasingOptions, isEasingMirrorEasingOptions, isEasingPingPongEasingOptions, isEasingRemapEasingOptions, isEasingRepeatEasingOptions, isEasingReverseEasingOptions, isEasingSampleBezierOptions, isEasingSampleEasingOptions, isEasingStaggerEasingOptions, isEasingStretchEasingOptions, isEasingValueOptions, isHelperOptions } from '../../../options';

/**
 * The stateless osbClient `Easing` base client.
 */
export abstract class Easing {
    /** The stateless native bridge configuration resolved by the `Easing` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Easing` must be bound to a stateless native bridge.');
    }

    /** The generated `Easing` API client bound to the stateless native bridge. */
    protected static get api(): object {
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
        return (await new EasingAPI(this.configuration).amplifyBezier(options)).value;
    }

    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @param amount The amplification amount.
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The amplified easing value
     */
    static async amplifyEasing(amount: number, easing: EasingModel, t: number): Promise<number>;
    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @param options Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @returns The amplified easing value
     */
    static async amplifyEasing(options: EasingAmplifyEasingOptions): Promise<number>;
    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @param options Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @returns The amplified easing value
     */
    static async amplifyEasing(optionsOrAmount?: EasingAmplifyEasingOptions | number, easing?: EasingModel, t?: number): Promise<number> {
        const options: EasingAmplifyEasingOptions = isEasingAmplifyEasingOptions(optionsOrAmount)
            ? optionsOrAmount
            : ({ amount: optionsOrAmount, easing: easing, t: t } as EasingAmplifyEasingOptions);
        return (await new EasingAPI(this.configuration).amplifyEasing(options)).value;
    }

    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param easing The easing function.
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @returns The eased value at `t`
     */
    static async applyEasing(easing: EasingModel, t: number): Promise<number>;
    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param options An easing evaluation request.
     *
     * @returns The eased value at `t`
     */
    static async applyEasing(options: ApplyEasingOptions): Promise<number>;
    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param options An easing evaluation request.
     *
     * @returns The eased value at `t`
     */
    static async applyEasing(optionsOrEasing?: ApplyEasingOptions | EasingModel, t?: number): Promise<number> {
        const options: ApplyEasingOptions = isApplyEasingOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, t: t } as ApplyEasingOptions);
        return (await new EasingAPI(this.configuration).applyEasing(options)).value;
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
        return (await new EasingAPI(this.configuration).bezierValue(options)).value;
    }

    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param a The first easing.
     * @param b The second easing.
     * @param t The normalized time.
     *
     * @returns The blended easing value
     */
    static async blendEasing(a: EasingModel, b: EasingModel, t: number): Promise<number>;
    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param a The first easing.
     * @param b The second easing.
     * @param t The normalized time.
     * @param amount The blend amount (default `0.5`).
     *
     * @returns The blended easing value
     */
    static async blendEasing(a: EasingModel, b: EasingModel, t: number, amount: number | null): Promise<number>;
    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param options Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @returns The blended easing value
     */
    static async blendEasing(options: EasingBlendEasingOptions): Promise<number>;
    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param options Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @returns The blended easing value
     */
    static async blendEasing(optionsOrA?: EasingBlendEasingOptions | EasingModel, b?: EasingModel, t?: number, amount?: number | null): Promise<number> {
        const options: EasingBlendEasingOptions = isEasingBlendEasingOptions(optionsOrA)
            ? optionsOrA
            : ({ a: optionsOrA, b: b, t: t, amount: amount } as EasingBlendEasingOptions);
        return (await new EasingAPI(this.configuration).blendEasing(options)).value;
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
        return (await new EasingAPI(this.configuration).call(options)).value;
    }

    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * @param inner The inner easing.
     * @param outer The outer easing.
     * @param t The normalized time.
     *
     * @returns The composed easing value
     */
    static async composeEasing(inner: EasingModel, outer: EasingModel, t: number): Promise<number>;
    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * @param options Compose two easing functions as outer(inner(t)).
     *
     * @returns The composed easing value
     */
    static async composeEasing(options: EasingComposeEasingOptions): Promise<number>;
    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * @param options Compose two easing functions as outer(inner(t)).
     *
     * @returns The composed easing value
     */
    static async composeEasing(optionsOrInner?: EasingComposeEasingOptions | EasingModel, outer?: EasingModel, t?: number): Promise<number> {
        const options: EasingComposeEasingOptions = isEasingComposeEasingOptions(optionsOrInner)
            ? optionsOrInner
            : ({ inner: optionsOrInner, outer: outer, t: t } as EasingComposeEasingOptions);
        return (await new EasingAPI(this.configuration).composeEasing(options)).value;
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static async easingValue(t: number): Promise<number>;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing A named easing (used when `cubicBezier` is absent).
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static async easingValue(t: number, easing: EasingModel | null): Promise<number>;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing A named easing (used when `cubicBezier` is absent).
     * @param cubicBezier A CSS-style cubic-bezier easing.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static async easingValue(t: number, easing: EasingModel | null, cubicBezier: CubicBezierEasing | null): Promise<number>;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param options A named-or-custom easing evaluation request.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static async easingValue(options: EasingValueOptions): Promise<number>;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param options A named-or-custom easing evaluation request.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static async easingValue(optionsOrT?: EasingValueOptions | number, easing?: EasingModel | null, cubicBezier?: CubicBezierEasing | null): Promise<number> {
        const options: EasingValueOptions = isEasingValueOptions(optionsOrT)
            ? optionsOrT
            : ({ t: optionsOrT, easing: easing, cubicBezier: cubicBezier } as EasingValueOptions);
        return (await new EasingAPI(this.configuration).easingValue(options)).value;
    }

    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The mirrored easing value
     */
    static async mirrorEasing(easing: EasingModel, t: number): Promise<number>;
    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @param options Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @returns The mirrored easing value
     */
    static async mirrorEasing(options: EasingMirrorEasingOptions): Promise<number>;
    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @param options Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @returns The mirrored easing value
     */
    static async mirrorEasing(optionsOrEasing?: EasingMirrorEasingOptions | EasingModel, t?: number): Promise<number> {
        const options: EasingMirrorEasingOptions = isEasingMirrorEasingOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, t: t } as EasingMirrorEasingOptions);
        return (await new EasingAPI(this.configuration).mirrorEasing(options)).value;
    }

    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The ping-ponged easing value
     */
    static async pingPongEasing(easing: EasingModel, t: number): Promise<number>;
    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @param options Run an easing forward over the first half and backward over the second.
     *
     * @returns The ping-ponged easing value
     */
    static async pingPongEasing(options: EasingPingPongEasingOptions): Promise<number>;
    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @param options Run an easing forward over the first half and backward over the second.
     *
     * @returns The ping-ponged easing value
     */
    static async pingPongEasing(optionsOrEasing?: EasingPingPongEasingOptions | EasingModel, t?: number): Promise<number> {
        const options: EasingPingPongEasingOptions = isEasingPingPongEasingOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, t: t } as EasingPingPongEasingOptions);
        return (await new EasingAPI(this.configuration).pingPongEasing(options)).value;
    }

    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @param segments The piecewise remap segments.
     * @param t The normalized time.
     *
     * @returns The remapped easing value
     */
    static async remapEasing(segments: EasingSegment[], t: number): Promise<number>;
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
    static async remapEasing(optionsOrSegments?: EasingRemapEasingOptions | EasingSegment[], t?: number): Promise<number> {
        const options: EasingRemapEasingOptions = isEasingRemapEasingOptions(optionsOrSegments)
            ? optionsOrSegments
            : ({ segments: optionsOrSegments, t: t } as EasingRemapEasingOptions);
        return (await new EasingAPI(this.configuration).remapEasing(options)).value;
    }

    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The repeated easing value
     */
    static async repeatEasing(easing: EasingModel, t: number): Promise<number>;
    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     * @param count The repeat count (default `2`).
     *
     * @returns The repeated easing value
     */
    static async repeatEasing(easing: EasingModel, t: number, count: number | null): Promise<number>;
    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param options Tile an easing function a number of times across normalized time.
     *
     * @returns The repeated easing value
     */
    static async repeatEasing(options: EasingRepeatEasingOptions): Promise<number>;
    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param options Tile an easing function a number of times across normalized time.
     *
     * @returns The repeated easing value
     */
    static async repeatEasing(optionsOrEasing?: EasingRepeatEasingOptions | EasingModel, t?: number, count?: number | null): Promise<number> {
        const options: EasingRepeatEasingOptions = isEasingRepeatEasingOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, t: t, count: count } as EasingRepeatEasingOptions);
        return (await new EasingAPI(this.configuration).repeatEasing(options)).value;
    }

    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The time-reversed easing value
     */
    static async reverseEasing(easing: EasingModel, t: number): Promise<number>;
    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @param options Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @returns The time-reversed easing value
     */
    static async reverseEasing(options: EasingReverseEasingOptions): Promise<number>;
    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @param options Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @returns The time-reversed easing value
     */
    static async reverseEasing(optionsOrEasing?: EasingReverseEasingOptions | EasingModel, t?: number): Promise<number> {
        const options: EasingReverseEasingOptions = isEasingReverseEasingOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, t: t } as EasingReverseEasingOptions);
        return (await new EasingAPI(this.configuration).reverseEasing(options)).value;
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
        return (await new EasingAPI(this.configuration).sampleBezier(options)).value;
    }

    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param easing The easing function.
     *
     * @returns The evenly spaced easing samples
     */
    static async sampleEasing(easing: EasingModel): Promise<number[]>;
    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param easing The easing function.
     * @param count The sample count (default `8`).
     *
     * @returns The evenly spaced easing samples
     */
    static async sampleEasing(easing: EasingModel, count: number | null): Promise<number[]>;
    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param options Sample a named easing function into a list of evenly spaced values.
     *
     * @returns The evenly spaced easing samples
     */
    static async sampleEasing(options: EasingSampleEasingOptions): Promise<number[]>;
    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param options Sample a named easing function into a list of evenly spaced values.
     *
     * @returns The evenly spaced easing samples
     */
    static async sampleEasing(optionsOrEasing?: EasingSampleEasingOptions | EasingModel, count?: number | null): Promise<number[]> {
        const options: EasingSampleEasingOptions = isEasingSampleEasingOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, count: count } as EasingSampleEasingOptions);
        return (await new EasingAPI(this.configuration).sampleEasing(options)).value;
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
        return (await new EasingAPI(this.configuration).staggerEasing(options)).value;
    }

    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @param easing The easing function.
     * @param from The remap range start.
     * @param t The normalized time.
     * @param to The remap range end.
     *
     * @returns The eased value over the remapped subrange
     */
    static async stretchEasing(easing: EasingModel, from: number, t: number, to: number): Promise<number>;
    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @param options Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @returns The eased value over the remapped subrange
     */
    static async stretchEasing(options: EasingStretchEasingOptions): Promise<number>;
    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @param options Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @returns The eased value over the remapped subrange
     */
    static async stretchEasing(optionsOrEasing?: EasingStretchEasingOptions | EasingModel, from?: number, t?: number, to?: number): Promise<number> {
        const options: EasingStretchEasingOptions = isEasingStretchEasingOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, from: from, t: t, to: to } as EasingStretchEasingOptions);
        return (await new EasingAPI(this.configuration).stretchEasing(options)).value;
    }
}
