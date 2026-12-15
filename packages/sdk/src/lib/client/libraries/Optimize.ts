import { OptimizeAPI } from '../../api/OptimizeAPI';
import type { ExportSettingsInput } from '../../models/ExportSettingsInput';
import type { OptimizeOptionsInput } from '../../models/OptimizeOptionsInput';
import type { OptimizeOsuResult } from '../../models/OptimizeOsuResult';
import type { OptimizeResult } from '../../models/OptimizeResult';
import type { Storyboard } from '../../models/Storyboard';
import type { ExportOsbOptions, ExportStoryboardOptions, OptimizeOptions, OptimizeOsuOptions, OptimizeStoryboardOptions } from '../options';
import { isExportOsbOptions, isExportStoryboardOptions, isOptimizeOptions, isOptimizeOsuOptions, isOptimizeStoryboardOptions } from '../options';

/**
 * The clean `Optimize` client.
 */
export class Optimize {
    constructor(private readonly api: OptimizeAPI) {}

    static instanceOf(value: unknown): value is Optimize {
        return value instanceof Optimize;
    }

    /**
     * A direct `.osb` export request from raw text.
     *
     * @param text The `.osb` storyboard text to re-export.
     *
     * @returns The exported `.osb` text
     */
    async exportOsb(text: string): Promise<string>;
    /**
     * A direct `.osb` export request from raw text.
     *
     * @param text The `.osb` storyboard text to re-export.
     * @param _export Optional writer/export settings.
     *
     * @returns The exported `.osb` text
     */
    async exportOsb(text: string, _export: ExportSettingsInput | null): Promise<string>;
    /**
     * A direct `.osb` export request from raw text.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @returns The exported `.osb` text
     */
    async exportOsb(options: ExportOsbOptions): Promise<string>;
    async exportOsb(optionsOrText?: ExportOsbOptions | string, _export?: ExportSettingsInput | null): Promise<string> {
        const options: ExportOsbOptions = isExportOsbOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText, export: _export } as ExportOsbOptions);
        return (await this.api.exportOsb(options)).value;
    }

    /**
     * A direct `.osb` export request from a storyboard model.
     *
     * @param storyboard The storyboard model to export.
     *
     * @returns The exported `.osb` text
     */
    async exportStoryboard(storyboard: Storyboard): Promise<string>;
    /**
     * A direct `.osb` export request from a storyboard model.
     *
     * @param storyboard The storyboard model to export.
     * @param _export Optional writer/export settings.
     *
     * @returns The exported `.osb` text
     */
    async exportStoryboard(storyboard: Storyboard, _export: ExportSettingsInput | null): Promise<string>;
    /**
     * A direct `.osb` export request from a storyboard model.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @returns The exported `.osb` text
     */
    async exportStoryboard(options: ExportStoryboardOptions): Promise<string>;
    async exportStoryboard(optionsOrStoryboard?: ExportStoryboardOptions | Storyboard, _export?: ExportSettingsInput | null): Promise<string> {
        const options: ExportStoryboardOptions = isExportStoryboardOptions(optionsOrStoryboard)
            ? optionsOrStoryboard
            : ({ storyboard: optionsOrStoryboard, export: _export } as ExportStoryboardOptions);
        return (await this.api.exportStoryboard(options)).value;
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
     * @param options The optimization options.
     * @param text The `.osb` storyboard text.
     * @param _export Optional writer/export settings for the optimized `.osb` text.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeOsb(options: OptimizeOptionsInput, text: string, _export: ExportSettingsInput | null): Promise<OptimizeResult>;
    /**
     * An `.osb` optimization request.
     *
     * @param options An `.osb` optimization request.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeOsb(options: OptimizeOptions): Promise<OptimizeResult>;
    async optimizeOsb(optionsOrOptions?: OptimizeOptions | OptimizeOptionsInput, text?: string, _export?: ExportSettingsInput | null): Promise<OptimizeResult> {
        const options: OptimizeOptions = isOptimizeOptions(optionsOrOptions)
            ? optionsOrOptions
            : ({ options: optionsOrOptions, text: text, export: _export } as OptimizeOptions);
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
     * @param options The optimization options.
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     * @param _export Optional writer/export settings for the optimized `.osb` text.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeStoryboard(options: OptimizeOptionsInput, storyboard: Storyboard, _export: ExportSettingsInput | null): Promise<OptimizeResult>;
    /**
     * A live-model optimization/export request.
     *
     * @param options A live-model optimization/export request.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeStoryboard(options: OptimizeStoryboardOptions): Promise<OptimizeResult>;
    async optimizeStoryboard(optionsOrOptions?: OptimizeStoryboardOptions | OptimizeOptionsInput, storyboard?: Storyboard, _export?: ExportSettingsInput | null): Promise<OptimizeResult> {
        const options: OptimizeStoryboardOptions = isOptimizeStoryboardOptions(optionsOrOptions)
            ? optionsOrOptions
            : ({ options: optionsOrOptions, storyboard: storyboard, export: _export } as OptimizeStoryboardOptions);
        return this.api.optimizeStoryboard(options);
    }
}
