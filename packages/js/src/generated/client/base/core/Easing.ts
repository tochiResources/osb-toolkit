import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { EasingAPI } from '../../../api/easing/EasingAPI';
import type { EasingSegment } from '../../../models/easing/EasingSegment';
import type { OsbEasing } from '../../../models/easing/OsbEasing';
import type { ApplyEasingOptions, EasingAmplifyBezierOptions, EasingAmplifyEasingOptions, EasingBezierValueOptions, EasingBlendEasingOptions, EasingComposeEasingOptions, EasingMirrorEasingOptions, EasingPingPongEasingOptions, EasingRemapEasingOptions, EasingRepeatEasingOptions, EasingReverseEasingOptions, EasingSampleBezierOptions, EasingSampleEasingOptions, EasingStaggerEasingOptions, EasingStretchEasingOptions, EasingValueOptions, HelperOptions } from '../../options';
import { isApplyEasingOptions, isEasingAmplifyBezierOptions, isEasingAmplifyEasingOptions, isEasingBezierValueOptions, isEasingBlendEasingOptions, isEasingComposeEasingOptions, isEasingMirrorEasingOptions, isEasingPingPongEasingOptions, isEasingRemapEasingOptions, isEasingRepeatEasingOptions, isEasingReverseEasingOptions, isEasingSampleBezierOptions, isEasingSampleEasingOptions, isEasingStaggerEasingOptions, isEasingStretchEasingOptions, isEasingValueOptions, isHelperOptions } from '../../options';
import type { CommandEasing } from '../../options';
import { normalizeCommandEasing } from '../../options';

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
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param t The normalized time.
     *
     * @returns The amplified cubic-bezier easing value at `t`
     */
    static amplifyBezier(x1: number, y1: number, x2: number, y2: number, t: number): number;
    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param t The normalized time.
     * @param options The remaining options (`amount`).
     *
     * @returns The amplified cubic-bezier easing value at `t`
     */
    static amplifyBezier(x1: number, y1: number, x2: number, y2: number, t: number, options?: Omit<EasingAmplifyBezierOptions, 'x1' | 'y1' | 'x2' | 'y2' | 't'>): number;
    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param options Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @returns The amplified cubic-bezier easing value at `t`
     */
    static amplifyBezier(options: EasingAmplifyBezierOptions): number;
    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param options Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @returns The amplified cubic-bezier easing value at `t`
     */
    static amplifyBezier(...args: unknown[]): number {
        const options: EasingAmplifyBezierOptions =
            args.length === 1 && isEasingAmplifyBezierOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ x1: args[0], y1: args[1], x2: args[2], y2: args[3], t: args[4] } as EasingAmplifyBezierOptions)
            : args.length === 6
            ? ({ ...(args[5] as object | undefined), x1: args[0], y1: args[1], x2: args[2], y2: args[3], t: args[4] } as EasingAmplifyBezierOptions)
            : (() => {
                  throw new TypeError(`amplifyBezier: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).amplifyBezier(options)).value;
    }

    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     * @param amount The amplification amount.
     *
     * @returns The amplified easing value
     */
    static amplifyEasing(easing: OsbEasing, t: number, amount: number): number;
    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @param options Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @returns The amplified easing value
     */
    static amplifyEasing(options: EasingAmplifyEasingOptions): number;
    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @param options Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @returns The amplified easing value
     */
    static amplifyEasing(...args: unknown[]): number {
        const options: EasingAmplifyEasingOptions =
            args.length === 1 && isEasingAmplifyEasingOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ easing: args[0], t: args[1], amount: args[2] } as EasingAmplifyEasingOptions)
            : (() => {
                  throw new TypeError(`amplifyEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).amplifyEasing(options)).value;
    }

    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param easing The easing function.
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @returns The eased value at `t`
     */
    static applyEasing(easing: OsbEasing, t: number): number;
    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param options An easing evaluation request.
     *
     * @returns The eased value at `t`
     */
    static applyEasing(options: ApplyEasingOptions): number;
    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param options An easing evaluation request.
     *
     * @returns The eased value at `t`
     */
    static applyEasing(...args: unknown[]): number {
        const options: ApplyEasingOptions =
            args.length === 1 && isApplyEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as ApplyEasingOptions)
            : (() => {
                  throw new TypeError(`applyEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).applyEasing(options)).value;
    }

    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param t The normalized time.
     *
     * @returns The cubic-bezier easing value at `t`
     */
    static bezierValue(x1: number, y1: number, x2: number, y2: number, t: number): number;
    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @param options Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @returns The cubic-bezier easing value at `t`
     */
    static bezierValue(options: EasingBezierValueOptions): number;
    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @param options Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @returns The cubic-bezier easing value at `t`
     */
    static bezierValue(...args: unknown[]): number {
        const options: EasingBezierValueOptions =
            args.length === 1 && isEasingBezierValueOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ x1: args[0], y1: args[1], x2: args[2], y2: args[3], t: args[4] } as EasingBezierValueOptions)
            : (() => {
                  throw new TypeError(`bezierValue: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).bezierValue(options)).value;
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
    static blendEasing(a: OsbEasing, b: OsbEasing, t: number): number;
    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param a The first easing.
     * @param b The second easing.
     * @param t The normalized time.
     * @param options The remaining options (`amount`).
     *
     * @returns The blended easing value
     */
    static blendEasing(a: OsbEasing, b: OsbEasing, t: number, options?: Omit<EasingBlendEasingOptions, 'a' | 'b' | 't'>): number;
    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param options Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @returns The blended easing value
     */
    static blendEasing(options: EasingBlendEasingOptions): number;
    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param options Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @returns The blended easing value
     */
    static blendEasing(...args: unknown[]): number {
        const options: EasingBlendEasingOptions =
            args.length === 1 && isEasingBlendEasingOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as EasingBlendEasingOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), a: args[0], b: args[1], t: args[2] } as EasingBlendEasingOptions)
            : (() => {
                  throw new TypeError(`blendEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).blendEasing(options)).value;
    }

    /**
     * Dispatch a raw easing helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
     */
    static call(name: string): unknown;
    /**
     * Dispatch a raw easing helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
     */
    static call(name: string, input: unknown): unknown;
    /**
     * Dispatch a raw easing helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
     */
    static call(options: HelperOptions): unknown;
    /**
     * Dispatch a raw easing helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).call(options)).value;
    }

    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * @param outer The outer easing.
     * @param inner The inner easing.
     * @param t The normalized time.
     *
     * @returns The composed easing value
     */
    static composeEasing(outer: OsbEasing, inner: OsbEasing, t: number): number;
    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * @param options Compose two easing functions as outer(inner(t)).
     *
     * @returns The composed easing value
     */
    static composeEasing(options: EasingComposeEasingOptions): number;
    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * @param options Compose two easing functions as outer(inner(t)).
     *
     * @returns The composed easing value
     */
    static composeEasing(...args: unknown[]): number {
        const options: EasingComposeEasingOptions =
            args.length === 1 && isEasingComposeEasingOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ outer: args[0], inner: args[1], t: args[2] } as EasingComposeEasingOptions)
            : (() => {
                  throw new TypeError(`composeEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).composeEasing(options)).value;
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static easingValue(t: number): number;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing The easing function or custom cubic-bezier curve.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static easingValue(t: number, easing: CommandEasing): number;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param options A named-or-custom easing evaluation request.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static easingValue(options: EasingValueOptions): number;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param options A named-or-custom easing evaluation request.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static easingValue(...args: unknown[]): number {
        const options: EasingValueOptions =
            args.length === 1 && isEasingValueOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ t: args[0] } as EasingValueOptions)
            : args.length === 2
            ? ({ t: args[0], easing: args[1] } as EasingValueOptions)
            : (() => {
                  throw new TypeError(`easingValue: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).easingValue(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<EasingAPI['easingValue']>[0])).value;
    }

    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The mirrored easing value
     */
    static mirrorEasing(easing: OsbEasing, t: number): number;
    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @param options Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @returns The mirrored easing value
     */
    static mirrorEasing(options: EasingMirrorEasingOptions): number;
    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @param options Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @returns The mirrored easing value
     */
    static mirrorEasing(...args: unknown[]): number {
        const options: EasingMirrorEasingOptions =
            args.length === 1 && isEasingMirrorEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as EasingMirrorEasingOptions)
            : (() => {
                  throw new TypeError(`mirrorEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).mirrorEasing(options)).value;
    }

    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The ping-ponged easing value
     */
    static pingPongEasing(easing: OsbEasing, t: number): number;
    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @param options Run an easing forward over the first half and backward over the second.
     *
     * @returns The ping-ponged easing value
     */
    static pingPongEasing(options: EasingPingPongEasingOptions): number;
    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @param options Run an easing forward over the first half and backward over the second.
     *
     * @returns The ping-ponged easing value
     */
    static pingPongEasing(...args: unknown[]): number {
        const options: EasingPingPongEasingOptions =
            args.length === 1 && isEasingPingPongEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as EasingPingPongEasingOptions)
            : (() => {
                  throw new TypeError(`pingPongEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).pingPongEasing(options)).value;
    }

    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @param segments The piecewise remap segments.
     * @param t The normalized time.
     *
     * @returns The remapped easing value
     */
    static remapEasing(segments: EasingSegment[], t: number): number;
    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @param options Evaluate a piecewise easing remap defined by segments.
     *
     * @returns The remapped easing value
     */
    static remapEasing(options: EasingRemapEasingOptions): number;
    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @param options Evaluate a piecewise easing remap defined by segments.
     *
     * @returns The remapped easing value
     */
    static remapEasing(...args: unknown[]): number {
        const options: EasingRemapEasingOptions =
            args.length === 1 && isEasingRemapEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ segments: args[0], t: args[1] } as EasingRemapEasingOptions)
            : (() => {
                  throw new TypeError(`remapEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).remapEasing(options)).value;
    }

    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The repeated easing value
     */
    static repeatEasing(easing: OsbEasing, t: number): number;
    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     * @param options The remaining options (`count`).
     *
     * @returns The repeated easing value
     */
    static repeatEasing(easing: OsbEasing, t: number, options?: Omit<EasingRepeatEasingOptions, 'easing' | 't'>): number;
    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param options Tile an easing function a number of times across normalized time.
     *
     * @returns The repeated easing value
     */
    static repeatEasing(options: EasingRepeatEasingOptions): number;
    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param options Tile an easing function a number of times across normalized time.
     *
     * @returns The repeated easing value
     */
    static repeatEasing(...args: unknown[]): number {
        const options: EasingRepeatEasingOptions =
            args.length === 1 && isEasingRepeatEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as EasingRepeatEasingOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), easing: args[0], t: args[1] } as EasingRepeatEasingOptions)
            : (() => {
                  throw new TypeError(`repeatEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).repeatEasing(options)).value;
    }

    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The time-reversed easing value
     */
    static reverseEasing(easing: OsbEasing, t: number): number;
    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @param options Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @returns The time-reversed easing value
     */
    static reverseEasing(options: EasingReverseEasingOptions): number;
    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @param options Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @returns The time-reversed easing value
     */
    static reverseEasing(...args: unknown[]): number {
        const options: EasingReverseEasingOptions =
            args.length === 1 && isEasingReverseEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as EasingReverseEasingOptions)
            : (() => {
                  throw new TypeError(`reverseEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).reverseEasing(options)).value;
    }

    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static sampleBezier(x1: number, y1: number, x2: number, y2: number): number[];
    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param options The remaining options (`count`).
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static sampleBezier(x1: number, y1: number, x2: number, y2: number, options?: Omit<EasingSampleBezierOptions, 'x1' | 'y1' | 'x2' | 'y2'>): number[];
    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param options Sample a cubic-bezier easing curve into a list of values.
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static sampleBezier(options: EasingSampleBezierOptions): number[];
    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param options Sample a cubic-bezier easing curve into a list of values.
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static sampleBezier(...args: unknown[]): number[] {
        const options: EasingSampleBezierOptions =
            args.length === 1 && isEasingSampleBezierOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ x1: args[0], y1: args[1], x2: args[2], y2: args[3] } as EasingSampleBezierOptions)
            : args.length === 5
            ? ({ ...(args[4] as object | undefined), x1: args[0], y1: args[1], x2: args[2], y2: args[3] } as EasingSampleBezierOptions)
            : (() => {
                  throw new TypeError(`sampleBezier: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).sampleBezier(options)).value;
    }

    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param easing The easing function.
     *
     * @returns The evenly spaced easing samples
     */
    static sampleEasing(easing: OsbEasing): number[];
    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param easing The easing function.
     * @param options The remaining options (`count`).
     *
     * @returns The evenly spaced easing samples
     */
    static sampleEasing(easing: OsbEasing, options?: Omit<EasingSampleEasingOptions, 'easing'>): number[];
    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param options Sample a named easing function into a list of evenly spaced values.
     *
     * @returns The evenly spaced easing samples
     */
    static sampleEasing(options: EasingSampleEasingOptions): number[];
    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param options Sample a named easing function into a list of evenly spaced values.
     *
     * @returns The evenly spaced easing samples
     */
    static sampleEasing(...args: unknown[]): number[] {
        const options: EasingSampleEasingOptions =
            args.length === 1 && isEasingSampleEasingOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ easing: args[0] } as EasingSampleEasingOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), easing: args[0] } as EasingSampleEasingOptions)
            : (() => {
                  throw new TypeError(`sampleEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).sampleEasing(options)).value;
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @param index The stagger index.
     * @param step The stagger step.
     *
     * @returns The stagger offset in milliseconds
     */
    static staggerEasing(index: number, step: number): number;
    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @returns The stagger offset in milliseconds
     */
    static staggerEasing(options: EasingStaggerEasingOptions): number;
    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @returns The stagger offset in milliseconds
     */
    static staggerEasing(...args: unknown[]): number {
        const options: EasingStaggerEasingOptions =
            args.length === 1 && isEasingStaggerEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ index: args[0], step: args[1] } as EasingStaggerEasingOptions)
            : (() => {
                  throw new TypeError(`staggerEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).staggerEasing(options)).value;
    }

    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     * @param from The remap range start.
     * @param to The remap range end.
     *
     * @returns The eased value over the remapped subrange
     */
    static stretchEasing(easing: OsbEasing, t: number, from: number, to: number): number;
    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @param options Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @returns The eased value over the remapped subrange
     */
    static stretchEasing(options: EasingStretchEasingOptions): number;
    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @param options Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @returns The eased value over the remapped subrange
     */
    static stretchEasing(...args: unknown[]): number {
        const options: EasingStretchEasingOptions =
            args.length === 1 && isEasingStretchEasingOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ easing: args[0], t: args[1], from: args[2], to: args[3] } as EasingStretchEasingOptions)
            : (() => {
                  throw new TypeError(`stretchEasing: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new EasingAPI(this.configuration).stretchEasing(options)).value;
    }
}
