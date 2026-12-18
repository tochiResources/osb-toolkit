import type { Configuration } from '../../../runtime';
import { OptimizeAPI } from '../../../api/optimize/OptimizeAPI';
import type { ExportSettings } from '../../../models/io/ExportSettings';
import type { OptimizeOptions } from '../../../models/optimize/OptimizeOptions';
import type { OptimizeOsuResult } from '../../../models/api/optimize/OptimizeOsuResult';
import type { OptimizeResult } from '../../../models/api/optimize/OptimizeResult';
import type { Storyboard } from '../../../models/storyboard/Storyboard';
import type { OptimizeOsuOptions, OptimizeRequestOptions, OptimizeStoryboardOptions } from '../../options';
import { isOptimizeOsuOptions, isOptimizeRequestOptions, isOptimizeStoryboardOptions } from '../../options';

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
}
