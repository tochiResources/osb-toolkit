import type { Configuration } from '../../../../runtime';
import { DiagnosticsAPI } from '../../../../api/diagnostics/DiagnosticsAPI';
import type { Beatmap } from '../../../../models/beatmap/Beatmap';
import type { DiagnosticReport } from '../../../../models/diagnostics/DiagnosticReport';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { DiagnoseBeatmapOptions, DiagnoseStoryboardOptions, TextRequestOptions } from '../../../options';
import { isDiagnoseBeatmapOptions, isDiagnoseStoryboardOptions, isTextRequestOptions } from '../../../options';

/**
 * The stateless osbClient `Diagnostics` base client.
 */
export abstract class Diagnostics {
    /** The stateless native bridge configuration resolved by the `Diagnostics` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Diagnostics` must be bound to a stateless native bridge.');
    }

    /** The generated `Diagnostics` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Diagnostics` must be bound to a stateless native bridge.');
    }

    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param beatmap The beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    static async diagnoseBeatmap(beatmap: Beatmap): Promise<DiagnosticReport>;
    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param options A diagnostics request for the beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    static async diagnoseBeatmap(options: DiagnoseBeatmapOptions): Promise<DiagnosticReport>;
    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param options A diagnostics request for the beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    static async diagnoseBeatmap(optionsOrBeatmap?: DiagnoseBeatmapOptions | Beatmap): Promise<DiagnosticReport> {
        const options: DiagnoseBeatmapOptions = isDiagnoseBeatmapOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap } as DiagnoseBeatmapOptions);
        return new DiagnosticsAPI(this.configuration).diagnoseBeatmap(options);
    }

    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param text The text payload.
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    static async diagnoseOsb(text: string): Promise<DiagnosticReport>;
    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    static async diagnoseOsb(options: TextRequestOptions): Promise<DiagnosticReport>;
    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    static async diagnoseOsb(optionsOrText?: TextRequestOptions | string): Promise<DiagnosticReport> {
        const options: TextRequestOptions = isTextRequestOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextRequestOptions);
        return new DiagnosticsAPI(this.configuration).diagnoseOsb(options);
    }

    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param text The text payload.
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    static async diagnoseOsu(text: string): Promise<DiagnosticReport>;
    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    static async diagnoseOsu(options: TextRequestOptions): Promise<DiagnosticReport>;
    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    static async diagnoseOsu(optionsOrText?: TextRequestOptions | string): Promise<DiagnosticReport> {
        const options: TextRequestOptions = isTextRequestOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextRequestOptions);
        return new DiagnosticsAPI(this.configuration).diagnoseOsu(options);
    }

    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param storyboard The storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    static async diagnoseStoryboard(storyboard: Storyboard): Promise<DiagnosticReport>;
    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param options A diagnostics request for the storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    static async diagnoseStoryboard(options: DiagnoseStoryboardOptions): Promise<DiagnosticReport>;
    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param options A diagnostics request for the storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    static async diagnoseStoryboard(optionsOrStoryboard?: DiagnoseStoryboardOptions | Storyboard): Promise<DiagnosticReport> {
        const options: DiagnoseStoryboardOptions = isDiagnoseStoryboardOptions(optionsOrStoryboard)
            ? optionsOrStoryboard
            : ({ storyboard: optionsOrStoryboard } as DiagnoseStoryboardOptions);
        return new DiagnosticsAPI(this.configuration).diagnoseStoryboard(options);
    }
}
