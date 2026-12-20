import type { Configuration } from '../../../runtime';
import { EasingAPI } from '../../../api/easing/EasingAPI';
import { syncBridgeCall } from '../../../bridge';
import type { EasingSegment } from '../../../models/easing/EasingSegment';
import type { OsbEasing } from '../../../models/easing/OsbEasing';
import { ApplyEasingRequestToJSON } from '../../../models/api/easing/ApplyEasingRequest';
import { EasingAmplifyBezierRequestToJSON } from '../../../models/api/easing/EasingAmplifyBezierRequest';
import { EasingAmplifyEasingRequestToJSON } from '../../../models/api/easing/EasingAmplifyEasingRequest';
import { EasingBezierValueRequestToJSON } from '../../../models/api/easing/EasingBezierValueRequest';
import { EasingBlendEasingRequestToJSON } from '../../../models/api/easing/EasingBlendEasingRequest';
import { EasingComposeEasingRequestToJSON } from '../../../models/api/easing/EasingComposeEasingRequest';
import { EasingMirrorEasingRequestToJSON } from '../../../models/api/easing/EasingMirrorEasingRequest';
import { EasingPingPongEasingRequestToJSON } from '../../../models/api/easing/EasingPingPongEasingRequest';
import { EasingRemapEasingRequestToJSON } from '../../../models/api/easing/EasingRemapEasingRequest';
import { EasingRepeatEasingRequestToJSON } from '../../../models/api/easing/EasingRepeatEasingRequest';
import { EasingResultFromJSON } from '../../../models/api/easing/EasingResult';
import { EasingReverseEasingRequestToJSON } from '../../../models/api/easing/EasingReverseEasingRequest';
import { EasingSampleBezierRequestToJSON } from '../../../models/api/easing/EasingSampleBezierRequest';
import { EasingSampleEasingRequestToJSON } from '../../../models/api/easing/EasingSampleEasingRequest';
import { EasingStaggerEasingRequestToJSON } from '../../../models/api/easing/EasingStaggerEasingRequest';
import { EasingStretchEasingRequestToJSON } from '../../../models/api/easing/EasingStretchEasingRequest';
import { EasingValueRequestToJSON } from '../../../models/api/easing/EasingValueRequest';
import { HelperRequestToJSON } from '../../../models/api/core/HelperRequest';
import { HelperResultFromJSON } from '../../../models/api/core/HelperResult';
import { NumberListResultFromJSON } from '../../../models/api/core/NumberListResult';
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
    static async amplifyBezier(x1: number, y1: number, x2: number, y2: number, t: number): Promise<number>;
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
    static async amplifyBezier(x1: number, y1: number, x2: number, y2: number, t: number, options?: Omit<EasingAmplifyBezierOptions, 'x1' | 'y1' | 'x2' | 'y2' | 't'>): Promise<number>;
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
    static async amplifyBezier(...args: unknown[]): Promise<number> {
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
        return (await new EasingAPI(this.configuration).amplifyBezier(options)).value;
    }

    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * Synchronous variant of `amplifyBezier`.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param t The normalized time.
     *
     * @returns The amplified cubic-bezier easing value at `t`
     */
    static amplifyBezierSync(x1: number, y1: number, x2: number, y2: number, t: number): number;
    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * Synchronous variant of `amplifyBezier`.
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
    static amplifyBezierSync(x1: number, y1: number, x2: number, y2: number, t: number, options?: Omit<EasingAmplifyBezierOptions, 'x1' | 'y1' | 'x2' | 'y2' | 't'>): number;
    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * Synchronous variant of `amplifyBezier`.
     *
     * @param options Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @returns The amplified cubic-bezier easing value at `t`
     */
    static amplifyBezierSync(options: EasingAmplifyBezierOptions): number;
    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * Synchronous variant of `amplifyBezier`.
     *
     * @param options Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @returns The amplified cubic-bezier easing value at `t`
     */
    static amplifyBezierSync(...args: unknown[]): number {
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
        return (syncBridgeCall(this.configuration, 'Easing.amplifyBezier', EasingAmplifyBezierRequestToJSON(options), EasingResultFromJSON)).value;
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
    static async amplifyEasing(easing: OsbEasing, t: number, amount: number): Promise<number>;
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
    static async amplifyEasing(...args: unknown[]): Promise<number> {
        const options: EasingAmplifyEasingOptions =
            args.length === 1 && isEasingAmplifyEasingOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ easing: args[0], t: args[1], amount: args[2] } as EasingAmplifyEasingOptions)
            : (() => {
                  throw new TypeError(`amplifyEasing: unsupported arguments`);
              })();
        return (await new EasingAPI(this.configuration).amplifyEasing(options)).value;
    }

    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * Synchronous variant of `amplifyEasing`.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     * @param amount The amplification amount.
     *
     * @returns The amplified easing value
     */
    static amplifyEasingSync(easing: OsbEasing, t: number, amount: number): number;
    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * Synchronous variant of `amplifyEasing`.
     *
     * @param options Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @returns The amplified easing value
     */
    static amplifyEasingSync(options: EasingAmplifyEasingOptions): number;
    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * Synchronous variant of `amplifyEasing`.
     *
     * @param options Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @returns The amplified easing value
     */
    static amplifyEasingSync(...args: unknown[]): number {
        const options: EasingAmplifyEasingOptions =
            args.length === 1 && isEasingAmplifyEasingOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ easing: args[0], t: args[1], amount: args[2] } as EasingAmplifyEasingOptions)
            : (() => {
                  throw new TypeError(`amplifyEasing: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Easing.amplifyEasing', EasingAmplifyEasingRequestToJSON(options), EasingResultFromJSON)).value;
    }

    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param easing The easing function.
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @returns The eased value at `t`
     */
    static async applyEasing(easing: OsbEasing, t: number): Promise<number>;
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
    static async applyEasing(...args: unknown[]): Promise<number> {
        const options: ApplyEasingOptions =
            args.length === 1 && isApplyEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as ApplyEasingOptions)
            : (() => {
                  throw new TypeError(`applyEasing: unsupported arguments`);
              })();
        return (await new EasingAPI(this.configuration).applyEasing(options)).value;
    }

    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * Synchronous variant of `applyEasing`.
     *
     * @param easing The easing function.
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @returns The eased value at `t`
     */
    static applyEasingSync(easing: OsbEasing, t: number): number;
    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * Synchronous variant of `applyEasing`.
     *
     * @param options An easing evaluation request.
     *
     * @returns The eased value at `t`
     */
    static applyEasingSync(options: ApplyEasingOptions): number;
    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * Synchronous variant of `applyEasing`.
     *
     * @param options An easing evaluation request.
     *
     * @returns The eased value at `t`
     */
    static applyEasingSync(...args: unknown[]): number {
        const options: ApplyEasingOptions =
            args.length === 1 && isApplyEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as ApplyEasingOptions)
            : (() => {
                  throw new TypeError(`applyEasing: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Easing.applyEasing', ApplyEasingRequestToJSON(options), EasingResultFromJSON)).value;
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
    static async bezierValue(x1: number, y1: number, x2: number, y2: number, t: number): Promise<number>;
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
    static async bezierValue(...args: unknown[]): Promise<number> {
        const options: EasingBezierValueOptions =
            args.length === 1 && isEasingBezierValueOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ x1: args[0], y1: args[1], x2: args[2], y2: args[3], t: args[4] } as EasingBezierValueOptions)
            : (() => {
                  throw new TypeError(`bezierValue: unsupported arguments`);
              })();
        return (await new EasingAPI(this.configuration).bezierValue(options)).value;
    }

    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * Synchronous variant of `bezierValue`.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param t The normalized time.
     *
     * @returns The cubic-bezier easing value at `t`
     */
    static bezierValueSync(x1: number, y1: number, x2: number, y2: number, t: number): number;
    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * Synchronous variant of `bezierValue`.
     *
     * @param options Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @returns The cubic-bezier easing value at `t`
     */
    static bezierValueSync(options: EasingBezierValueOptions): number;
    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * Synchronous variant of `bezierValue`.
     *
     * @param options Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @returns The cubic-bezier easing value at `t`
     */
    static bezierValueSync(...args: unknown[]): number {
        const options: EasingBezierValueOptions =
            args.length === 1 && isEasingBezierValueOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ x1: args[0], y1: args[1], x2: args[2], y2: args[3], t: args[4] } as EasingBezierValueOptions)
            : (() => {
                  throw new TypeError(`bezierValue: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Easing.bezierValue', EasingBezierValueRequestToJSON(options), EasingResultFromJSON)).value;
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
    static async blendEasing(a: OsbEasing, b: OsbEasing, t: number): Promise<number>;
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
    static async blendEasing(a: OsbEasing, b: OsbEasing, t: number, options?: Omit<EasingBlendEasingOptions, 'a' | 'b' | 't'>): Promise<number>;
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
    static async blendEasing(...args: unknown[]): Promise<number> {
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
        return (await new EasingAPI(this.configuration).blendEasing(options)).value;
    }

    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * Synchronous variant of `blendEasing`.
     *
     * @param a The first easing.
     * @param b The second easing.
     * @param t The normalized time.
     *
     * @returns The blended easing value
     */
    static blendEasingSync(a: OsbEasing, b: OsbEasing, t: number): number;
    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * Synchronous variant of `blendEasing`.
     *
     * @param a The first easing.
     * @param b The second easing.
     * @param t The normalized time.
     * @param options The remaining options (`amount`).
     *
     * @returns The blended easing value
     */
    static blendEasingSync(a: OsbEasing, b: OsbEasing, t: number, options?: Omit<EasingBlendEasingOptions, 'a' | 'b' | 't'>): number;
    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * Synchronous variant of `blendEasing`.
     *
     * @param options Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @returns The blended easing value
     */
    static blendEasingSync(options: EasingBlendEasingOptions): number;
    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * Synchronous variant of `blendEasing`.
     *
     * @param options Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @returns The blended easing value
     */
    static blendEasingSync(...args: unknown[]): number {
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
        return (syncBridgeCall(this.configuration, 'Easing.blendEasing', EasingBlendEasingRequestToJSON(options), EasingResultFromJSON)).value;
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
        return (await new EasingAPI(this.configuration).call(options)).value;
    }

    /**
     * Dispatch a raw easing helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
     */
    static callSync(name: string): unknown;
    /**
     * Dispatch a raw easing helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
     */
    static callSync(name: string, input: unknown): unknown;
    /**
     * Dispatch a raw easing helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
     */
    static callSync(options: HelperOptions): unknown;
    /**
     * Dispatch a raw easing helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The scalar easing value or sample list returned by the invoked easing helper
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
        return (syncBridgeCall(this.configuration, 'Easing.call', HelperRequestToJSON(options), HelperResultFromJSON)).value;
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
    static async composeEasing(outer: OsbEasing, inner: OsbEasing, t: number): Promise<number>;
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
    static async composeEasing(...args: unknown[]): Promise<number> {
        const options: EasingComposeEasingOptions =
            args.length === 1 && isEasingComposeEasingOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ outer: args[0], inner: args[1], t: args[2] } as EasingComposeEasingOptions)
            : (() => {
                  throw new TypeError(`composeEasing: unsupported arguments`);
              })();
        return (await new EasingAPI(this.configuration).composeEasing(options)).value;
    }

    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * Synchronous variant of `composeEasing`.
     *
     * @param outer The outer easing.
     * @param inner The inner easing.
     * @param t The normalized time.
     *
     * @returns The composed easing value
     */
    static composeEasingSync(outer: OsbEasing, inner: OsbEasing, t: number): number;
    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * Synchronous variant of `composeEasing`.
     *
     * @param options Compose two easing functions as outer(inner(t)).
     *
     * @returns The composed easing value
     */
    static composeEasingSync(options: EasingComposeEasingOptions): number;
    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * Synchronous variant of `composeEasing`.
     *
     * @param options Compose two easing functions as outer(inner(t)).
     *
     * @returns The composed easing value
     */
    static composeEasingSync(...args: unknown[]): number {
        const options: EasingComposeEasingOptions =
            args.length === 1 && isEasingComposeEasingOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ outer: args[0], inner: args[1], t: args[2] } as EasingComposeEasingOptions)
            : (() => {
                  throw new TypeError(`composeEasing: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Easing.composeEasing', EasingComposeEasingRequestToJSON(options), EasingResultFromJSON)).value;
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
     * @param easing The easing function or custom cubic-bezier curve.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static async easingValue(t: number, easing: CommandEasing): Promise<number>;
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
    static async easingValue(...args: unknown[]): Promise<number> {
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
        return (await new EasingAPI(this.configuration).easingValue(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<EasingAPI['easingValue']>[0])).value;
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * Synchronous variant of `easingValue`.
     *
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static easingValueSync(t: number): number;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * Synchronous variant of `easingValue`.
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing The easing function or custom cubic-bezier curve.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static easingValueSync(t: number, easing: CommandEasing): number;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * Synchronous variant of `easingValue`.
     *
     * @param options A named-or-custom easing evaluation request.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static easingValueSync(options: EasingValueOptions): number;
    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * Synchronous variant of `easingValue`.
     *
     * @param options A named-or-custom easing evaluation request.
     *
     * @returns The eased value at `t` for the named or cubic-bezier easing
     */
    static easingValueSync(...args: unknown[]): number {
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
        return (syncBridgeCall(this.configuration, 'Easing.easingValue', EasingValueRequestToJSON(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<EasingAPI['easingValue']>[0]), EasingResultFromJSON)).value;
    }

    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The mirrored easing value
     */
    static async mirrorEasing(easing: OsbEasing, t: number): Promise<number>;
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
    static async mirrorEasing(...args: unknown[]): Promise<number> {
        const options: EasingMirrorEasingOptions =
            args.length === 1 && isEasingMirrorEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as EasingMirrorEasingOptions)
            : (() => {
                  throw new TypeError(`mirrorEasing: unsupported arguments`);
              })();
        return (await new EasingAPI(this.configuration).mirrorEasing(options)).value;
    }

    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * Synchronous variant of `mirrorEasing`.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The mirrored easing value
     */
    static mirrorEasingSync(easing: OsbEasing, t: number): number;
    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * Synchronous variant of `mirrorEasing`.
     *
     * @param options Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @returns The mirrored easing value
     */
    static mirrorEasingSync(options: EasingMirrorEasingOptions): number;
    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * Synchronous variant of `mirrorEasing`.
     *
     * @param options Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @returns The mirrored easing value
     */
    static mirrorEasingSync(...args: unknown[]): number {
        const options: EasingMirrorEasingOptions =
            args.length === 1 && isEasingMirrorEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as EasingMirrorEasingOptions)
            : (() => {
                  throw new TypeError(`mirrorEasing: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Easing.mirrorEasing', EasingMirrorEasingRequestToJSON(options), EasingResultFromJSON)).value;
    }

    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The ping-ponged easing value
     */
    static async pingPongEasing(easing: OsbEasing, t: number): Promise<number>;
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
    static async pingPongEasing(...args: unknown[]): Promise<number> {
        const options: EasingPingPongEasingOptions =
            args.length === 1 && isEasingPingPongEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as EasingPingPongEasingOptions)
            : (() => {
                  throw new TypeError(`pingPongEasing: unsupported arguments`);
              })();
        return (await new EasingAPI(this.configuration).pingPongEasing(options)).value;
    }

    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * Synchronous variant of `pingPongEasing`.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The ping-ponged easing value
     */
    static pingPongEasingSync(easing: OsbEasing, t: number): number;
    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * Synchronous variant of `pingPongEasing`.
     *
     * @param options Run an easing forward over the first half and backward over the second.
     *
     * @returns The ping-ponged easing value
     */
    static pingPongEasingSync(options: EasingPingPongEasingOptions): number;
    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * Synchronous variant of `pingPongEasing`.
     *
     * @param options Run an easing forward over the first half and backward over the second.
     *
     * @returns The ping-ponged easing value
     */
    static pingPongEasingSync(...args: unknown[]): number {
        const options: EasingPingPongEasingOptions =
            args.length === 1 && isEasingPingPongEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as EasingPingPongEasingOptions)
            : (() => {
                  throw new TypeError(`pingPongEasing: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Easing.pingPongEasing', EasingPingPongEasingRequestToJSON(options), EasingResultFromJSON)).value;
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
    static async remapEasing(...args: unknown[]): Promise<number> {
        const options: EasingRemapEasingOptions =
            args.length === 1 && isEasingRemapEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ segments: args[0], t: args[1] } as EasingRemapEasingOptions)
            : (() => {
                  throw new TypeError(`remapEasing: unsupported arguments`);
              })();
        return (await new EasingAPI(this.configuration).remapEasing(options)).value;
    }

    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * Synchronous variant of `remapEasing`.
     *
     * @param segments The piecewise remap segments.
     * @param t The normalized time.
     *
     * @returns The remapped easing value
     */
    static remapEasingSync(segments: EasingSegment[], t: number): number;
    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * Synchronous variant of `remapEasing`.
     *
     * @param options Evaluate a piecewise easing remap defined by segments.
     *
     * @returns The remapped easing value
     */
    static remapEasingSync(options: EasingRemapEasingOptions): number;
    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * Synchronous variant of `remapEasing`.
     *
     * @param options Evaluate a piecewise easing remap defined by segments.
     *
     * @returns The remapped easing value
     */
    static remapEasingSync(...args: unknown[]): number {
        const options: EasingRemapEasingOptions =
            args.length === 1 && isEasingRemapEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ segments: args[0], t: args[1] } as EasingRemapEasingOptions)
            : (() => {
                  throw new TypeError(`remapEasing: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Easing.remapEasing', EasingRemapEasingRequestToJSON(options), EasingResultFromJSON)).value;
    }

    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The repeated easing value
     */
    static async repeatEasing(easing: OsbEasing, t: number): Promise<number>;
    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     * @param options The remaining options (`count`).
     *
     * @returns The repeated easing value
     */
    static async repeatEasing(easing: OsbEasing, t: number, options?: Omit<EasingRepeatEasingOptions, 'easing' | 't'>): Promise<number>;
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
    static async repeatEasing(...args: unknown[]): Promise<number> {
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
        return (await new EasingAPI(this.configuration).repeatEasing(options)).value;
    }

    /**
     * Tile an easing function a number of times across normalized time.
     *
     * Synchronous variant of `repeatEasing`.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The repeated easing value
     */
    static repeatEasingSync(easing: OsbEasing, t: number): number;
    /**
     * Tile an easing function a number of times across normalized time.
     *
     * Synchronous variant of `repeatEasing`.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     * @param options The remaining options (`count`).
     *
     * @returns The repeated easing value
     */
    static repeatEasingSync(easing: OsbEasing, t: number, options?: Omit<EasingRepeatEasingOptions, 'easing' | 't'>): number;
    /**
     * Tile an easing function a number of times across normalized time.
     *
     * Synchronous variant of `repeatEasing`.
     *
     * @param options Tile an easing function a number of times across normalized time.
     *
     * @returns The repeated easing value
     */
    static repeatEasingSync(options: EasingRepeatEasingOptions): number;
    /**
     * Tile an easing function a number of times across normalized time.
     *
     * Synchronous variant of `repeatEasing`.
     *
     * @param options Tile an easing function a number of times across normalized time.
     *
     * @returns The repeated easing value
     */
    static repeatEasingSync(...args: unknown[]): number {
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
        return (syncBridgeCall(this.configuration, 'Easing.repeatEasing', EasingRepeatEasingRequestToJSON(options), EasingResultFromJSON)).value;
    }

    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The time-reversed easing value
     */
    static async reverseEasing(easing: OsbEasing, t: number): Promise<number>;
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
    static async reverseEasing(...args: unknown[]): Promise<number> {
        const options: EasingReverseEasingOptions =
            args.length === 1 && isEasingReverseEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as EasingReverseEasingOptions)
            : (() => {
                  throw new TypeError(`reverseEasing: unsupported arguments`);
              })();
        return (await new EasingAPI(this.configuration).reverseEasing(options)).value;
    }

    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * Synchronous variant of `reverseEasing`.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @returns The time-reversed easing value
     */
    static reverseEasingSync(easing: OsbEasing, t: number): number;
    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * Synchronous variant of `reverseEasing`.
     *
     * @param options Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @returns The time-reversed easing value
     */
    static reverseEasingSync(options: EasingReverseEasingOptions): number;
    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * Synchronous variant of `reverseEasing`.
     *
     * @param options Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @returns The time-reversed easing value
     */
    static reverseEasingSync(...args: unknown[]): number {
        const options: EasingReverseEasingOptions =
            args.length === 1 && isEasingReverseEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ easing: args[0], t: args[1] } as EasingReverseEasingOptions)
            : (() => {
                  throw new TypeError(`reverseEasing: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Easing.reverseEasing', EasingReverseEasingRequestToJSON(options), EasingResultFromJSON)).value;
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
    static async sampleBezier(x1: number, y1: number, x2: number, y2: number): Promise<number[]>;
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
    static async sampleBezier(x1: number, y1: number, x2: number, y2: number, options?: Omit<EasingSampleBezierOptions, 'x1' | 'y1' | 'x2' | 'y2'>): Promise<number[]>;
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
    static async sampleBezier(...args: unknown[]): Promise<number[]> {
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
        return (await new EasingAPI(this.configuration).sampleBezier(options)).value;
    }

    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * Synchronous variant of `sampleBezier`.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static sampleBezierSync(x1: number, y1: number, x2: number, y2: number): number[];
    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * Synchronous variant of `sampleBezier`.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param options The remaining options (`count`).
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static sampleBezierSync(x1: number, y1: number, x2: number, y2: number, options?: Omit<EasingSampleBezierOptions, 'x1' | 'y1' | 'x2' | 'y2'>): number[];
    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * Synchronous variant of `sampleBezier`.
     *
     * @param options Sample a cubic-bezier easing curve into a list of values.
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static sampleBezierSync(options: EasingSampleBezierOptions): number[];
    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * Synchronous variant of `sampleBezier`.
     *
     * @param options Sample a cubic-bezier easing curve into a list of values.
     *
     * @returns The evenly spaced cubic-bezier samples
     */
    static sampleBezierSync(...args: unknown[]): number[] {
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
        return (syncBridgeCall(this.configuration, 'Easing.sampleBezier', EasingSampleBezierRequestToJSON(options), NumberListResultFromJSON)).value;
    }

    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param easing The easing function.
     *
     * @returns The evenly spaced easing samples
     */
    static async sampleEasing(easing: OsbEasing): Promise<number[]>;
    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param easing The easing function.
     * @param options The remaining options (`count`).
     *
     * @returns The evenly spaced easing samples
     */
    static async sampleEasing(easing: OsbEasing, options?: Omit<EasingSampleEasingOptions, 'easing'>): Promise<number[]>;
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
    static async sampleEasing(...args: unknown[]): Promise<number[]> {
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
        return (await new EasingAPI(this.configuration).sampleEasing(options)).value;
    }

    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * Synchronous variant of `sampleEasing`.
     *
     * @param easing The easing function.
     *
     * @returns The evenly spaced easing samples
     */
    static sampleEasingSync(easing: OsbEasing): number[];
    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * Synchronous variant of `sampleEasing`.
     *
     * @param easing The easing function.
     * @param options The remaining options (`count`).
     *
     * @returns The evenly spaced easing samples
     */
    static sampleEasingSync(easing: OsbEasing, options?: Omit<EasingSampleEasingOptions, 'easing'>): number[];
    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * Synchronous variant of `sampleEasing`.
     *
     * @param options Sample a named easing function into a list of evenly spaced values.
     *
     * @returns The evenly spaced easing samples
     */
    static sampleEasingSync(options: EasingSampleEasingOptions): number[];
    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * Synchronous variant of `sampleEasing`.
     *
     * @param options Sample a named easing function into a list of evenly spaced values.
     *
     * @returns The evenly spaced easing samples
     */
    static sampleEasingSync(...args: unknown[]): number[] {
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
        return (syncBridgeCall(this.configuration, 'Easing.sampleEasing', EasingSampleEasingRequestToJSON(options), NumberListResultFromJSON)).value;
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
    static async staggerEasing(...args: unknown[]): Promise<number> {
        const options: EasingStaggerEasingOptions =
            args.length === 1 && isEasingStaggerEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ index: args[0], step: args[1] } as EasingStaggerEasingOptions)
            : (() => {
                  throw new TypeError(`staggerEasing: unsupported arguments`);
              })();
        return (await new EasingAPI(this.configuration).staggerEasing(options)).value;
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * Synchronous variant of `staggerEasing`.
     *
     * @param index The stagger index.
     * @param step The stagger step.
     *
     * @returns The stagger offset in milliseconds
     */
    static staggerEasingSync(index: number, step: number): number;
    /**
     * Return the stagger offset for an element index and step.
     *
     * Synchronous variant of `staggerEasing`.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @returns The stagger offset in milliseconds
     */
    static staggerEasingSync(options: EasingStaggerEasingOptions): number;
    /**
     * Return the stagger offset for an element index and step.
     *
     * Synchronous variant of `staggerEasing`.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @returns The stagger offset in milliseconds
     */
    static staggerEasingSync(...args: unknown[]): number {
        const options: EasingStaggerEasingOptions =
            args.length === 1 && isEasingStaggerEasingOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ index: args[0], step: args[1] } as EasingStaggerEasingOptions)
            : (() => {
                  throw new TypeError(`staggerEasing: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Easing.staggerEasing', EasingStaggerEasingRequestToJSON(options), EasingResultFromJSON)).value;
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
    static async stretchEasing(easing: OsbEasing, t: number, from: number, to: number): Promise<number>;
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
    static async stretchEasing(...args: unknown[]): Promise<number> {
        const options: EasingStretchEasingOptions =
            args.length === 1 && isEasingStretchEasingOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ easing: args[0], t: args[1], from: args[2], to: args[3] } as EasingStretchEasingOptions)
            : (() => {
                  throw new TypeError(`stretchEasing: unsupported arguments`);
              })();
        return (await new EasingAPI(this.configuration).stretchEasing(options)).value;
    }

    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * Synchronous variant of `stretchEasing`.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     * @param from The remap range start.
     * @param to The remap range end.
     *
     * @returns The eased value over the remapped subrange
     */
    static stretchEasingSync(easing: OsbEasing, t: number, from: number, to: number): number;
    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * Synchronous variant of `stretchEasing`.
     *
     * @param options Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @returns The eased value over the remapped subrange
     */
    static stretchEasingSync(options: EasingStretchEasingOptions): number;
    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * Synchronous variant of `stretchEasing`.
     *
     * @param options Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @returns The eased value over the remapped subrange
     */
    static stretchEasingSync(...args: unknown[]): number {
        const options: EasingStretchEasingOptions =
            args.length === 1 && isEasingStretchEasingOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ easing: args[0], t: args[1], from: args[2], to: args[3] } as EasingStretchEasingOptions)
            : (() => {
                  throw new TypeError(`stretchEasing: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Easing.stretchEasing', EasingStretchEasingRequestToJSON(options), EasingResultFromJSON)).value;
    }
}
