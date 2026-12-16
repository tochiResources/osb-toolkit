import type { Configuration } from '../../../../runtime';
import { OptimizeAPI } from '../../../../api/optimize/OptimizeAPI';
import type { ExportSettings } from '../../../../models/optimize/ExportSettings';
import type { OptimizeOptions } from '../../../../models/optimize/OptimizeOptions';
import type { OptimizeOsuResult } from '../../../../models/api/optimize/OptimizeOsuResult';
import type { OptimizeResult } from '../../../../models/api/optimize/OptimizeResult';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { ExportOsbOptions, ExportStoryboardOptions, OptimizeOsuOptions, OptimizeRequestOptions, OptimizeStoryboardOptions } from '../../../options';
import { isExportOsbOptions, isExportStoryboardOptions, isOptimizeOsuOptions, isOptimizeRequestOptions, isOptimizeStoryboardOptions } from '../../../options';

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
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(text: string): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     * @param exportSettings Optional writer/export settings.
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(text: string, exportSettings: ExportSettings | null): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(options: ExportOsbOptions): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @returns The exported `.osb` text
     */
    static async exportOsb(optionsOrText?: ExportOsbOptions | string, exportSettings?: ExportSettings | null): Promise<string> {
        const options: ExportOsbOptions = isExportOsbOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText, exportSettings: exportSettings } as ExportOsbOptions);
        return (await new OptimizeAPI(this.configuration).exportOsb(options)).value;
    }

    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(storyboard: Storyboard): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     * @param exportSettings Optional writer/export settings.
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(storyboard: Storyboard, exportSettings: ExportSettings | null): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(options: ExportStoryboardOptions): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @returns The exported `.osb` text
     */
    static async exportStoryboard(optionsOrStoryboard?: ExportStoryboardOptions | Storyboard, exportSettings?: ExportSettings | null): Promise<string> {
        const options: ExportStoryboardOptions = isExportStoryboardOptions(optionsOrStoryboard)
            ? optionsOrStoryboard
            : ({ storyboard: optionsOrStoryboard, exportSettings: exportSettings } as ExportStoryboardOptions);
        return (await new OptimizeAPI(this.configuration).exportStoryboard(options)).value;
    }

    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options The optimization options.
     * @param text The `.osb` storyboard text.
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeOsb(options: OptimizeOptions, text: string): Promise<OptimizeResult>;
    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options The optimization options.
     * @param text The `.osb` storyboard text.
     * @param exportSettings Optional writer/export settings for the optimized `.osb` text.
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeOsb(options: OptimizeOptions, text: string, exportSettings: ExportSettings | null): Promise<OptimizeResult>;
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
    static async optimizeOsb(optionsOrOptions?: OptimizeRequestOptions | OptimizeOptions, text?: string, exportSettings?: ExportSettings | null): Promise<OptimizeResult> {
        const options: OptimizeRequestOptions = isOptimizeRequestOptions(optionsOrOptions)
            ? optionsOrOptions
            : ({ options: optionsOrOptions, text: text, exportSettings: exportSettings } as OptimizeRequestOptions);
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
    static async optimizeOsu(optionsOrText?: OptimizeOsuOptions | string): Promise<OptimizeOsuResult> {
        const options: OptimizeOsuOptions = isOptimizeOsuOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as OptimizeOsuOptions);
        return new OptimizeAPI(this.configuration).optimizeOsu(options);
    }

    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options The optimization options.
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeStoryboard(options: OptimizeOptions, storyboard: Storyboard): Promise<OptimizeResult>;
    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options The optimization options.
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     * @param exportSettings Optional writer/export settings for the optimized `.osb` text.
     *
     * @returns The optimized `.osb` text and stats
     */
    static async optimizeStoryboard(options: OptimizeOptions, storyboard: Storyboard, exportSettings: ExportSettings | null): Promise<OptimizeResult>;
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
    static async optimizeStoryboard(optionsOrOptions?: OptimizeStoryboardOptions | OptimizeOptions, storyboard?: Storyboard, exportSettings?: ExportSettings | null): Promise<OptimizeResult> {
        const options: OptimizeStoryboardOptions = isOptimizeStoryboardOptions(optionsOrOptions)
            ? optionsOrOptions
            : ({ options: optionsOrOptions, storyboard: storyboard, exportSettings: exportSettings } as OptimizeStoryboardOptions);
        return new OptimizeAPI(this.configuration).optimizeStoryboard(options);
    }
}
