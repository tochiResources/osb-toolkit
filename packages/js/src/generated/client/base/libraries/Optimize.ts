import type { Configuration } from '../../../runtime';
import { OptimizeAPI } from '../../../api/optimize/OptimizeAPI';
import { syncBridgeCall } from '../../../bridge';
import type { ChannelKeyframe } from '../../../models/keyframe/ChannelKeyframe';
import type { KeyframesResult } from '../../../models/api/optimize/KeyframesResult';
import type { OptimizeOptions } from '../../../models/optimize/OptimizeOptions';
import type { OptimizeOsuResult } from '../../../models/api/optimize/OptimizeOsuResult';
import type { OptimizeReduceCommandsResult } from '../../../models/api/optimize/OptimizeReduceCommandsResult';
import type { OptimizeResult } from '../../../models/api/optimize/OptimizeResult';
import type { Storyboard } from '../../../models/storyboard/Storyboard';
import { KeyframesResultFromJSON } from '../../../models/api/optimize/KeyframesResult';
import { OptimizeOsuRequestToJSON } from '../../../models/api/optimize/OptimizeOsuRequest';
import { OptimizeOsuResultFromJSON } from '../../../models/api/optimize/OptimizeOsuResult';
import { OptimizeReduceCommandsRequestToJSON } from '../../../models/api/optimize/OptimizeReduceCommandsRequest';
import { OptimizeReduceCommandsResultFromJSON } from '../../../models/api/optimize/OptimizeReduceCommandsResult';
import { OptimizeReduceKeyframesRequestToJSON } from '../../../models/api/optimize/OptimizeReduceKeyframesRequest';
import { OptimizeRequestToJSON } from '../../../models/api/optimize/OptimizeRequest';
import { OptimizeResultFromJSON } from '../../../models/api/optimize/OptimizeResult';
import { OptimizeSmoothKeyframesRequestToJSON } from '../../../models/api/optimize/OptimizeSmoothKeyframesRequest';
import { OptimizeStoryboardRequestToJSON } from '../../../models/api/optimize/OptimizeStoryboardRequest';
import type { OptimizeOsuOptions, OptimizeReduceCommandsOptions, OptimizeReduceKeyframesOptions, OptimizeRequestOptions, OptimizeSmoothKeyframesOptions, OptimizeStoryboardOptions } from '../../options';
import { isOptimizeOsuOptions, isOptimizeReduceCommandsOptions, isOptimizeReduceKeyframesOptions, isOptimizeRequestOptions, isOptimizeSmoothKeyframesOptions, isOptimizeStoryboardOptions } from '../../options';

/**
 * The stateless osbClient `Optimize` base client.
 */
export abstract class Optimize {
    /** The stateless native bridge configuration resolved by the `Optimize` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Optimize` must be bound to a stateless native bridge.');
    }

    /** The generated `Optimize` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Optimize` must be bound to a stateless native bridge.');
    }

    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param text The `.osb` storyboard text.
     * @param options The optimization options.
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeOsb(text: string, options: OptimizeOptions): Promise<OptimizeResult>;
    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param text The `.osb` storyboard text.
     * @param options The optimization options.
     * @param moreOptions The remaining options (`exportSettings`).
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeOsb(text: string, options: OptimizeOptions, moreOptions?: Omit<OptimizeRequestOptions, 'text' | 'options'>): Promise<OptimizeResult>;
    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options An `.osb` optimization request.
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeOsb(options: OptimizeRequestOptions): Promise<OptimizeResult>;
    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options An `.osb` optimization request.
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeOsb(...args: unknown[]): Promise<OptimizeResult> {
        const options: OptimizeRequestOptions =
            args.length === 1 && isOptimizeRequestOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ text: args[0], options: args[1] } as OptimizeRequestOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), text: args[0], options: args[1] } as OptimizeRequestOptions)
            : (() => {
                  throw new TypeError(`optimizeOsb: unsupported arguments`);
              })();
        return new OptimizeAPI(this.configuration).optimizeOsb(options);
    }

    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * Synchronous variant of `optimizeOsb`.
     *
     * @param text The `.osb` storyboard text.
     * @param options The optimization options.
     *
     * @returns The optimized `.osb` text and stats
     */
    static optimizeOsbSync(text: string, options: OptimizeOptions): OptimizeResult;
    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * Synchronous variant of `optimizeOsb`.
     *
     * @param text The `.osb` storyboard text.
     * @param options The optimization options.
     * @param moreOptions The remaining options (`exportSettings`).
     *
     * @returns The optimized `.osb` text and stats
     */
    static optimizeOsbSync(text: string, options: OptimizeOptions, moreOptions?: Omit<OptimizeRequestOptions, 'text' | 'options'>): OptimizeResult;
    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * Synchronous variant of `optimizeOsb`.
     *
     * @param options An `.osb` optimization request.
     *
     * @returns The optimized `.osb` text and stats
     */
    static optimizeOsbSync(options: OptimizeRequestOptions): OptimizeResult;
    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * Synchronous variant of `optimizeOsb`.
     *
     * @param options An `.osb` optimization request.
     *
     * @returns The optimized `.osb` text and stats
     */
    static optimizeOsbSync(...args: unknown[]): OptimizeResult {
        const options: OptimizeRequestOptions =
            args.length === 1 && isOptimizeRequestOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ text: args[0], options: args[1] } as OptimizeRequestOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), text: args[0], options: args[1] } as OptimizeRequestOptions)
            : (() => {
                  throw new TypeError(`optimizeOsb: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Optimize.optimizeOsb', OptimizeRequestToJSON(options), OptimizeResultFromJSON);
    }

    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * @param text The `.osu` beatmap text.
     *
     * @returns The optimized `.osu` text and stats
     */
    static async optimizeOsu(text: string): Promise<OptimizeOsuResult>;
    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * @param options An `.osu` optimization request.
     *
     * @returns The optimized `.osu` text and stats
     */
    static async optimizeOsu(options: OptimizeOsuOptions): Promise<OptimizeOsuResult>;
    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * @param options An `.osu` optimization request.
     *
     * @returns The optimized `.osu` text and stats
     */
    static async optimizeOsu(...args: unknown[]): Promise<OptimizeOsuResult> {
        const options: OptimizeOsuOptions =
            args.length === 1 && isOptimizeOsuOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as OptimizeOsuOptions)
            : (() => {
                  throw new TypeError(`optimizeOsu: unsupported arguments`);
              })();
        return new OptimizeAPI(this.configuration).optimizeOsu(options);
    }

    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * Synchronous variant of `optimizeOsu`.
     *
     * @param text The `.osu` beatmap text.
     *
     * @returns The optimized `.osu` text and stats
     */
    static optimizeOsuSync(text: string): OptimizeOsuResult;
    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * Synchronous variant of `optimizeOsu`.
     *
     * @param options An `.osu` optimization request.
     *
     * @returns The optimized `.osu` text and stats
     */
    static optimizeOsuSync(options: OptimizeOsuOptions): OptimizeOsuResult;
    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * Synchronous variant of `optimizeOsu`.
     *
     * @param options An `.osu` optimization request.
     *
     * @returns The optimized `.osu` text and stats
     */
    static optimizeOsuSync(...args: unknown[]): OptimizeOsuResult {
        const options: OptimizeOsuOptions =
            args.length === 1 && isOptimizeOsuOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as OptimizeOsuOptions)
            : (() => {
                  throw new TypeError(`optimizeOsu: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Optimize.optimizeOsu', OptimizeOsuRequestToJSON(options), OptimizeOsuResultFromJSON);
    }

    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     * @param options The optimization options.
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeStoryboard(storyboard: Storyboard, options: OptimizeOptions): Promise<OptimizeResult>;
    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     * @param options The optimization options.
     * @param moreOptions The remaining options (`exportSettings`).
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeStoryboard(storyboard: Storyboard, options: OptimizeOptions, moreOptions?: Omit<OptimizeStoryboardOptions, 'storyboard' | 'options'>): Promise<OptimizeResult>;
    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options A live-model optimization/export request.
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeStoryboard(options: OptimizeStoryboardOptions): Promise<OptimizeResult>;
    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options A live-model optimization/export request.
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeStoryboard(...args: unknown[]): Promise<OptimizeResult> {
        const options: OptimizeStoryboardOptions =
            args.length === 1 && isOptimizeStoryboardOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ storyboard: args[0], options: args[1] } as OptimizeStoryboardOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), storyboard: args[0], options: args[1] } as OptimizeStoryboardOptions)
            : (() => {
                  throw new TypeError(`optimizeStoryboard: unsupported arguments`);
              })();
        return new OptimizeAPI(this.configuration).optimizeStoryboard(options);
    }

    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * Synchronous variant of `optimizeStoryboard`.
     *
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     * @param options The optimization options.
     *
     * @returns The optimized `.osb` text and stats
     */
    static optimizeStoryboardSync(storyboard: Storyboard, options: OptimizeOptions): OptimizeResult;
    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * Synchronous variant of `optimizeStoryboard`.
     *
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     * @param options The optimization options.
     * @param moreOptions The remaining options (`exportSettings`).
     *
     * @returns The optimized `.osb` text and stats
     */
    static optimizeStoryboardSync(storyboard: Storyboard, options: OptimizeOptions, moreOptions?: Omit<OptimizeStoryboardOptions, 'storyboard' | 'options'>): OptimizeResult;
    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * Synchronous variant of `optimizeStoryboard`.
     *
     * @param options A live-model optimization/export request.
     *
     * @returns The optimized `.osb` text and stats
     */
    static optimizeStoryboardSync(options: OptimizeStoryboardOptions): OptimizeResult;
    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * Synchronous variant of `optimizeStoryboard`.
     *
     * @param options A live-model optimization/export request.
     *
     * @returns The optimized `.osb` text and stats
     */
    static optimizeStoryboardSync(...args: unknown[]): OptimizeResult {
        const options: OptimizeStoryboardOptions =
            args.length === 1 && isOptimizeStoryboardOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ storyboard: args[0], options: args[1] } as OptimizeStoryboardOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), storyboard: args[0], options: args[1] } as OptimizeStoryboardOptions)
            : (() => {
                  throw new TypeError(`optimizeStoryboard: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Optimize.optimizeStoryboard', OptimizeStoryboardRequestToJSON(options), OptimizeResultFromJSON);
    }

    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * @param storyboard The storyboard model.
     *
     * @returns The reduced storyboard and counts
     */
    static async reduceCommands(storyboard: Storyboard): Promise<OptimizeReduceCommandsResult>;
    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * @param storyboard The storyboard model.
     * @param options The remaining options (`easingBake`, `sampling`, `timeStep`).
     *
     * @returns The reduced storyboard and counts
     */
    static async reduceCommands(storyboard: Storyboard, options?: Omit<OptimizeReduceCommandsOptions, 'storyboard'>): Promise<OptimizeReduceCommandsResult>;
    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * @param options `Optimize.reduceCommands`: resample and simplify an existing storyboard's commands with the generate sampling (per kind; loops and triggers kept).
     *
     * @returns The reduced storyboard and counts
     */
    static async reduceCommands(options: OptimizeReduceCommandsOptions): Promise<OptimizeReduceCommandsResult>;
    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * @param options `Optimize.reduceCommands`: resample and simplify an existing storyboard's commands with the generate sampling (per kind; loops and triggers kept).
     *
     * @returns The reduced storyboard and counts
     */
    static async reduceCommands(...args: unknown[]): Promise<OptimizeReduceCommandsResult> {
        const options: OptimizeReduceCommandsOptions =
            args.length === 1 && isOptimizeReduceCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ storyboard: args[0] } as OptimizeReduceCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), storyboard: args[0] } as OptimizeReduceCommandsOptions)
            : (() => {
                  throw new TypeError(`reduceCommands: unsupported arguments`);
              })();
        return new OptimizeAPI(this.configuration).reduceCommands(options);
    }

    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * Synchronous variant of `reduceCommands`.
     *
     * @param storyboard The storyboard model.
     *
     * @returns The reduced storyboard and counts
     */
    static reduceCommandsSync(storyboard: Storyboard): OptimizeReduceCommandsResult;
    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * Synchronous variant of `reduceCommands`.
     *
     * @param storyboard The storyboard model.
     * @param options The remaining options (`easingBake`, `sampling`, `timeStep`).
     *
     * @returns The reduced storyboard and counts
     */
    static reduceCommandsSync(storyboard: Storyboard, options?: Omit<OptimizeReduceCommandsOptions, 'storyboard'>): OptimizeReduceCommandsResult;
    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * Synchronous variant of `reduceCommands`.
     *
     * @param options `Optimize.reduceCommands`: resample and simplify an existing storyboard's commands with the generate sampling (per kind; loops and triggers kept).
     *
     * @returns The reduced storyboard and counts
     */
    static reduceCommandsSync(options: OptimizeReduceCommandsOptions): OptimizeReduceCommandsResult;
    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * Synchronous variant of `reduceCommands`.
     *
     * @param options `Optimize.reduceCommands`: resample and simplify an existing storyboard's commands with the generate sampling (per kind; loops and triggers kept).
     *
     * @returns The reduced storyboard and counts
     */
    static reduceCommandsSync(...args: unknown[]): OptimizeReduceCommandsResult {
        const options: OptimizeReduceCommandsOptions =
            args.length === 1 && isOptimizeReduceCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ storyboard: args[0] } as OptimizeReduceCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), storyboard: args[0] } as OptimizeReduceCommandsOptions)
            : (() => {
                  throw new TypeError(`reduceCommands: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Optimize.reduceCommands', OptimizeReduceCommandsRequestToJSON(options), OptimizeReduceCommandsResultFromJSON);
    }

    /**
     * Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
     *
     * @param keyframes The keyframes (any number of value components).
     *
     * @returns The reduced keyframes
     */
    static async reduceKeyframes(keyframes: ChannelKeyframe[]): Promise<KeyframesResult>;
    /**
     * Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
     *
     * @param keyframes The keyframes (any number of value components).
     * @param options The remaining options (`easingBake`, `sampling`).
     *
     * @returns The reduced keyframes
     */
    static async reduceKeyframes(keyframes: ChannelKeyframe[], options?: Omit<OptimizeReduceKeyframesOptions, 'keyframes'>): Promise<KeyframesResult>;
    /**
     * Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
     *
     * @param options `Optimize.reduceKeyframes`: simplify a keyframe list on its own.
     *
     * @returns The reduced keyframes
     */
    static async reduceKeyframes(options: OptimizeReduceKeyframesOptions): Promise<KeyframesResult>;
    /**
     * Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
     *
     * @param options `Optimize.reduceKeyframes`: simplify a keyframe list on its own.
     *
     * @returns The reduced keyframes
     */
    static async reduceKeyframes(...args: unknown[]): Promise<KeyframesResult> {
        const options: OptimizeReduceKeyframesOptions =
            args.length === 1 && isOptimizeReduceKeyframesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ keyframes: args[0] } as OptimizeReduceKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), keyframes: args[0] } as OptimizeReduceKeyframesOptions)
            : (() => {
                  throw new TypeError(`reduceKeyframes: unsupported arguments`);
              })();
        return new OptimizeAPI(this.configuration).reduceKeyframes(options);
    }

    /**
     * Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
     *
     * Synchronous variant of `reduceKeyframes`.
     *
     * @param keyframes The keyframes (any number of value components).
     *
     * @returns The reduced keyframes
     */
    static reduceKeyframesSync(keyframes: ChannelKeyframe[]): KeyframesResult;
    /**
     * Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
     *
     * Synchronous variant of `reduceKeyframes`.
     *
     * @param keyframes The keyframes (any number of value components).
     * @param options The remaining options (`easingBake`, `sampling`).
     *
     * @returns The reduced keyframes
     */
    static reduceKeyframesSync(keyframes: ChannelKeyframe[], options?: Omit<OptimizeReduceKeyframesOptions, 'keyframes'>): KeyframesResult;
    /**
     * Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
     *
     * Synchronous variant of `reduceKeyframes`.
     *
     * @param options `Optimize.reduceKeyframes`: simplify a keyframe list on its own.
     *
     * @returns The reduced keyframes
     */
    static reduceKeyframesSync(options: OptimizeReduceKeyframesOptions): KeyframesResult;
    /**
     * Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
     *
     * Synchronous variant of `reduceKeyframes`.
     *
     * @param options `Optimize.reduceKeyframes`: simplify a keyframe list on its own.
     *
     * @returns The reduced keyframes
     */
    static reduceKeyframesSync(...args: unknown[]): KeyframesResult {
        const options: OptimizeReduceKeyframesOptions =
            args.length === 1 && isOptimizeReduceKeyframesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ keyframes: args[0] } as OptimizeReduceKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), keyframes: args[0] } as OptimizeReduceKeyframesOptions)
            : (() => {
                  throw new TypeError(`reduceKeyframes: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Optimize.reduceKeyframes', OptimizeReduceKeyframesRequestToJSON(options), KeyframesResultFromJSON);
    }

    /**
     * Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
     *
     * @param keyframes The keyframes (any number of value components).
     *
     * @returns The smoothed keyframes
     */
    static async smoothKeyframes(keyframes: ChannelKeyframe[]): Promise<KeyframesResult>;
    /**
     * Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
     *
     * @param keyframes The keyframes (any number of value components).
     * @param options The remaining options (`easingBake`, `smoothing`).
     *
     * @returns The smoothed keyframes
     */
    static async smoothKeyframes(keyframes: ChannelKeyframe[], options?: Omit<OptimizeSmoothKeyframesOptions, 'keyframes'>): Promise<KeyframesResult>;
    /**
     * Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
     *
     * @param options `Optimize.smoothKeyframes`: remove jitter from a keyframe list without reducing it.
     *
     * @returns The smoothed keyframes
     */
    static async smoothKeyframes(options: OptimizeSmoothKeyframesOptions): Promise<KeyframesResult>;
    /**
     * Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
     *
     * @param options `Optimize.smoothKeyframes`: remove jitter from a keyframe list without reducing it.
     *
     * @returns The smoothed keyframes
     */
    static async smoothKeyframes(...args: unknown[]): Promise<KeyframesResult> {
        const options: OptimizeSmoothKeyframesOptions =
            args.length === 1 && isOptimizeSmoothKeyframesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ keyframes: args[0] } as OptimizeSmoothKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), keyframes: args[0] } as OptimizeSmoothKeyframesOptions)
            : (() => {
                  throw new TypeError(`smoothKeyframes: unsupported arguments`);
              })();
        return new OptimizeAPI(this.configuration).smoothKeyframes(options);
    }

    /**
     * Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
     *
     * Synchronous variant of `smoothKeyframes`.
     *
     * @param keyframes The keyframes (any number of value components).
     *
     * @returns The smoothed keyframes
     */
    static smoothKeyframesSync(keyframes: ChannelKeyframe[]): KeyframesResult;
    /**
     * Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
     *
     * Synchronous variant of `smoothKeyframes`.
     *
     * @param keyframes The keyframes (any number of value components).
     * @param options The remaining options (`easingBake`, `smoothing`).
     *
     * @returns The smoothed keyframes
     */
    static smoothKeyframesSync(keyframes: ChannelKeyframe[], options?: Omit<OptimizeSmoothKeyframesOptions, 'keyframes'>): KeyframesResult;
    /**
     * Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
     *
     * Synchronous variant of `smoothKeyframes`.
     *
     * @param options `Optimize.smoothKeyframes`: remove jitter from a keyframe list without reducing it.
     *
     * @returns The smoothed keyframes
     */
    static smoothKeyframesSync(options: OptimizeSmoothKeyframesOptions): KeyframesResult;
    /**
     * Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
     *
     * Synchronous variant of `smoothKeyframes`.
     *
     * @param options `Optimize.smoothKeyframes`: remove jitter from a keyframe list without reducing it.
     *
     * @returns The smoothed keyframes
     */
    static smoothKeyframesSync(...args: unknown[]): KeyframesResult {
        const options: OptimizeSmoothKeyframesOptions =
            args.length === 1 && isOptimizeSmoothKeyframesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ keyframes: args[0] } as OptimizeSmoothKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), keyframes: args[0] } as OptimizeSmoothKeyframesOptions)
            : (() => {
                  throw new TypeError(`smoothKeyframes: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Optimize.smoothKeyframes', OptimizeSmoothKeyframesRequestToJSON(options), KeyframesResultFromJSON);
    }
}
