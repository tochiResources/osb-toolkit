import { DiagnosticsAPI } from '../../api/DiagnosticsAPI';
import type { Beatmap } from '../../models/Beatmap';
import type { DiagnosticReport } from '../../models/DiagnosticReport';
import type { Storyboard } from '../../models/Storyboard';
import type { DiagnoseBeatmapOptions, DiagnoseStoryboardOptions, TextOptions } from '../options';
import { isDiagnoseBeatmapOptions, isDiagnoseStoryboardOptions, isTextOptions } from '../options';

/**
 * The clean `Diagnostics` client.
 */
export class Diagnostics {
    constructor(private readonly api: DiagnosticsAPI) {}

    static instanceOf(value: unknown): value is Diagnostics {
        return value instanceof Diagnostics;
    }

    /**
     * A diagnostics request for the beatmap model.
     *
     * @param beatmap The beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    async diagnoseBeatmap(beatmap: Beatmap): Promise<DiagnosticReport>;
    /**
     * A diagnostics request for the beatmap model.
     *
     * @param options A diagnostics request for the beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    async diagnoseBeatmap(options: DiagnoseBeatmapOptions): Promise<DiagnosticReport>;
    async diagnoseBeatmap(optionsOrBeatmap?: DiagnoseBeatmapOptions | Beatmap): Promise<DiagnosticReport> {
        const options: DiagnoseBeatmapOptions = isDiagnoseBeatmapOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap } as DiagnoseBeatmapOptions);
        return this.api.diagnoseBeatmap(options);
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param text The text payload.
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    async diagnoseOsb(text: string): Promise<DiagnosticReport>;
    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    async diagnoseOsb(options: TextOptions): Promise<DiagnosticReport>;
    async diagnoseOsb(optionsOrText?: TextOptions | string): Promise<DiagnosticReport> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return this.api.diagnoseOsb(options);
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param text The text payload.
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    async diagnoseOsu(text: string): Promise<DiagnosticReport>;
    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    async diagnoseOsu(options: TextOptions): Promise<DiagnosticReport>;
    async diagnoseOsu(optionsOrText?: TextOptions | string): Promise<DiagnosticReport> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return this.api.diagnoseOsu(options);
    }

    /**
     * A diagnostics request for the storyboard model.
     *
     * @param storyboard The storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    async diagnoseStoryboard(storyboard: Storyboard): Promise<DiagnosticReport>;
    /**
     * A diagnostics request for the storyboard model.
     *
     * @param options A diagnostics request for the storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    async diagnoseStoryboard(options: DiagnoseStoryboardOptions): Promise<DiagnosticReport>;
    async diagnoseStoryboard(optionsOrStoryboard?: DiagnoseStoryboardOptions | Storyboard): Promise<DiagnosticReport> {
        const options: DiagnoseStoryboardOptions = isDiagnoseStoryboardOptions(optionsOrStoryboard)
            ? optionsOrStoryboard
            : ({ storyboard: optionsOrStoryboard } as DiagnoseStoryboardOptions);
        return this.api.diagnoseStoryboard(options);
    }
}
