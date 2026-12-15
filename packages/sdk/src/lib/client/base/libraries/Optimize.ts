import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { OptimizeAPI } from '../../../api/OptimizeAPI';
import type { ExportSettingsInput } from '../../../models/ExportSettingsInput';
import type { OptimizeOptionsInput } from '../../../models/OptimizeOptionsInput';
import type { OptimizeOsuResult } from '../../../models/OptimizeOsuResult';
import type { OptimizeResult } from '../../../models/OptimizeResult';
import type { Storyboard } from '../../../models/Storyboard';
import type { ExportOsbOptions, ExportStoryboardOptions, OptimizeOptions, OptimizeOsuOptions, OptimizeStoryboardOptions } from '../../options';
import { isExportOsbOptions, isExportStoryboardOptions, isOptimizeOptions, isOptimizeOsuOptions, isOptimizeStoryboardOptions } from '../../options';

/**
 * The abstract osbClient `Optimize` base client.
 */
export abstract class Optimize implements Disposable {
    /** Creates a new `Optimize` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: OptimizeAPI
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     *
     * @returns The exported `.osb` text
     */
    async exportOsb(text: string): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     * @param exportSettings Optional writer/export settings.
     *
     * @returns The exported `.osb` text
     */
    async exportOsb(text: string, exportSettings: ExportSettingsInput | null): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @returns The exported `.osb` text
     */
    async exportOsb(options: ExportOsbOptions): Promise<string>;
    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @returns The exported `.osb` text
     */
    async exportOsb(optionsOrText?: ExportOsbOptions | string, exportSettings?: ExportSettingsInput | null): Promise<string> {
        const options: ExportOsbOptions = isExportOsbOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText, exportSettings: exportSettings } as ExportOsbOptions);
        return (await this.api.exportOsb(options)).value;
    }

    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     *
     * @returns The exported `.osb` text
     */
    async exportStoryboard(storyboard: Storyboard): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     * @param exportSettings Optional writer/export settings.
     *
     * @returns The exported `.osb` text
     */
    async exportStoryboard(storyboard: Storyboard, exportSettings: ExportSettingsInput | null): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @returns The exported `.osb` text
     */
    async exportStoryboard(options: ExportStoryboardOptions): Promise<string>;
    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @returns The exported `.osb` text
     */
    async exportStoryboard(optionsOrStoryboard?: ExportStoryboardOptions | Storyboard, exportSettings?: ExportSettingsInput | null): Promise<string> {
        const options: ExportStoryboardOptions = isExportStoryboardOptions(optionsOrStoryboard)
            ? optionsOrStoryboard
            : ({ storyboard: optionsOrStoryboard, exportSettings: exportSettings } as ExportStoryboardOptions);
        return (await this.api.exportStoryboard(options)).value;
    }

    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options The optimization options.
     * @param text The `.osb` storyboard text.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeOsb(options: OptimizeOptionsInput, text: string): Promise<OptimizeResult>;
    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options The optimization options.
     * @param text The `.osb` storyboard text.
     * @param exportSettings Optional writer/export settings for the optimized `.osb` text.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeOsb(options: OptimizeOptionsInput, text: string, exportSettings: ExportSettingsInput | null): Promise<OptimizeResult>;
    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options An `.osb` optimization request.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeOsb(options: OptimizeOptions): Promise<OptimizeResult>;
    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options An `.osb` optimization request.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeOsb(optionsOrOptions?: OptimizeOptions | OptimizeOptionsInput, text?: string, exportSettings?: ExportSettingsInput | null): Promise<OptimizeResult> {
        const options: OptimizeOptions = isOptimizeOptions(optionsOrOptions)
            ? optionsOrOptions
            : ({ options: optionsOrOptions, text: text, exportSettings: exportSettings } as OptimizeOptions);
        return this.api.optimizeOsb(options);
    }

    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * @param text The `.osu` beatmap text.
     *
     * @returns The optimized `.osu` text and stats
     */
    async optimizeOsu(text: string): Promise<OptimizeOsuResult>;
    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * @param options An `.osu` optimization request.
     *
     * @returns The optimized `.osu` text and stats
     */
    async optimizeOsu(options: OptimizeOsuOptions): Promise<OptimizeOsuResult>;
    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * @param options An `.osu` optimization request.
     *
     * @returns The optimized `.osu` text and stats
     */
    async optimizeOsu(optionsOrText?: OptimizeOsuOptions | string): Promise<OptimizeOsuResult> {
        const options: OptimizeOsuOptions = isOptimizeOsuOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as OptimizeOsuOptions);
        return this.api.optimizeOsu(options);
    }

    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options The optimization options.
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeStoryboard(options: OptimizeOptionsInput, storyboard: Storyboard): Promise<OptimizeResult>;
    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options The optimization options.
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     * @param exportSettings Optional writer/export settings for the optimized `.osb` text.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeStoryboard(options: OptimizeOptionsInput, storyboard: Storyboard, exportSettings: ExportSettingsInput | null): Promise<OptimizeResult>;
    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options A live-model optimization/export request.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeStoryboard(options: OptimizeStoryboardOptions): Promise<OptimizeResult>;
    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options A live-model optimization/export request.
     *
     * @returns The optimized `.osb` text and stats
     */
    async optimizeStoryboard(optionsOrOptions?: OptimizeStoryboardOptions | OptimizeOptionsInput, storyboard?: Storyboard, exportSettings?: ExportSettingsInput | null): Promise<OptimizeResult> {
        const options: OptimizeStoryboardOptions = isOptimizeStoryboardOptions(optionsOrOptions)
            ? optionsOrOptions
            : ({ options: optionsOrOptions, storyboard: storyboard, exportSettings: exportSettings } as OptimizeStoryboardOptions);
        return this.api.optimizeStoryboard(options);
    }
}
