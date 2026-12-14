import { OptimizeAPI } from '../../api/OptimizeAPI';
import type { OptimizeOptionsInput } from '../../models/OptimizeOptionsInput';
import type { OptimizeOsuResult } from '../../models/OptimizeOsuResult';
import type { OptimizeResult } from '../../models/OptimizeResult';
import type { Storyboard } from '../../models/Storyboard';
import type { OptimizeOptions, OptimizeOsuOptions, OptimizeStoryboardOptions } from '../options';
import { isOptimizeOptions, isOptimizeOsuOptions, isOptimizeStoryboardOptions } from '../options';

/**
 * The clean `Optimize` client.
 */
export class Optimize {
    constructor(private readonly api: OptimizeAPI) {}

    static instanceOf(value: unknown): value is Optimize {
        return value instanceof Optimize;
    }

    /**
     * An `.osb` optimization request.
     *
     * @param options The optimization options.
     * @param text The `.osb` storyboard text.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeOsb(options: OptimizeOptionsInput, text: string): Promise<OptimizeResult>;
    /**
     * An `.osb` optimization request.
     *
     * @param options An `.osb` optimization request.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeOsb(options: OptimizeOptions): Promise<OptimizeResult>;
    async optimizeOsb(optionsOrOptions?: OptimizeOptions | OptimizeOptionsInput, text?: string): Promise<OptimizeResult> {
        const options: OptimizeOptions = isOptimizeOptions(optionsOrOptions)
            ? optionsOrOptions
            : ({ options: optionsOrOptions, text: text } as OptimizeOptions);
        return this.api.optimizeOsb(options);
    }

    /**
     * An `.osu` optimization request.
     *
     * @param text The `.osu` beatmap text.
     *
     * @returns The optimized `.osu` text and stats
     */
    async optimizeOsu(text: string): Promise<OptimizeOsuResult>;
    /**
     * An `.osu` optimization request.
     *
     * @param options An `.osu` optimization request.
     *
     * @returns The optimized `.osu` text and stats
     */
    async optimizeOsu(options: OptimizeOsuOptions): Promise<OptimizeOsuResult>;
    async optimizeOsu(optionsOrText?: OptimizeOsuOptions | string): Promise<OptimizeOsuResult> {
        const options: OptimizeOsuOptions = isOptimizeOsuOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as OptimizeOsuOptions);
        return this.api.optimizeOsu(options);
    }

    /**
     * A live-model optimization/export request.
     *
     * @param options The optimization options.
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeStoryboard(options: OptimizeOptionsInput, storyboard: Storyboard): Promise<OptimizeResult>;
    /**
     * A live-model optimization/export request.
     *
     * @param options A live-model optimization/export request.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeStoryboard(options: OptimizeStoryboardOptions): Promise<OptimizeResult>;
    async optimizeStoryboard(optionsOrOptions?: OptimizeStoryboardOptions | OptimizeOptionsInput, storyboard?: Storyboard): Promise<OptimizeResult> {
        const options: OptimizeStoryboardOptions = isOptimizeStoryboardOptions(optionsOrOptions)
            ? optionsOrOptions
            : ({ options: optionsOrOptions, storyboard: storyboard } as OptimizeStoryboardOptions);
        return this.api.optimizeStoryboard(options);
    }
}
