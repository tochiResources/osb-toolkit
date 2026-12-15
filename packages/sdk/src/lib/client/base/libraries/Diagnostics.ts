import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { DiagnosticsAPI } from '../../../api/DiagnosticsAPI';
import type { Beatmap } from '../../../models/Beatmap';
import type { DiagnosticReport } from '../../../models/DiagnosticReport';
import type { Storyboard } from '../../../models/Storyboard';
import type { DiagnoseBeatmapOptions, DiagnoseStoryboardOptions, TextOptions } from '../../options';
import { isDiagnoseBeatmapOptions, isDiagnoseStoryboardOptions, isTextOptions } from '../../options';

/**
 * The abstract osbClient `Diagnostics` base client.
 */
export abstract class Diagnostics implements Disposable {
    /** Creates a new `Diagnostics` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: DiagnosticsAPI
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
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param beatmap The beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    async diagnoseBeatmap(beatmap: Beatmap): Promise<DiagnosticReport>;
    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param options A diagnostics request for the beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    async diagnoseBeatmap(options: DiagnoseBeatmapOptions): Promise<DiagnosticReport>;
    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param options A diagnostics request for the beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    async diagnoseBeatmap(optionsOrBeatmap?: DiagnoseBeatmapOptions | Beatmap): Promise<DiagnosticReport> {
        const options: DiagnoseBeatmapOptions = isDiagnoseBeatmapOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap } as DiagnoseBeatmapOptions);
        return this.api.diagnoseBeatmap(options);
    }

    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param text The text payload.
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    async diagnoseOsb(text: string): Promise<DiagnosticReport>;
    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    async diagnoseOsb(options: TextOptions): Promise<DiagnosticReport>;
    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    async diagnoseOsb(optionsOrText?: TextOptions | string): Promise<DiagnosticReport> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return this.api.diagnoseOsb(options);
    }

    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param text The text payload.
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    async diagnoseOsu(text: string): Promise<DiagnosticReport>;
    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    async diagnoseOsu(options: TextOptions): Promise<DiagnosticReport>;
    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    async diagnoseOsu(optionsOrText?: TextOptions | string): Promise<DiagnosticReport> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return this.api.diagnoseOsu(options);
    }

    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param storyboard The storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    async diagnoseStoryboard(storyboard: Storyboard): Promise<DiagnosticReport>;
    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param options A diagnostics request for the storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    async diagnoseStoryboard(options: DiagnoseStoryboardOptions): Promise<DiagnosticReport>;
    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param options A diagnostics request for the storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    async diagnoseStoryboard(optionsOrStoryboard?: DiagnoseStoryboardOptions | Storyboard): Promise<DiagnosticReport> {
        const options: DiagnoseStoryboardOptions = isDiagnoseStoryboardOptions(optionsOrStoryboard)
            ? optionsOrStoryboard
            : ({ storyboard: optionsOrStoryboard } as DiagnoseStoryboardOptions);
        return this.api.diagnoseStoryboard(options);
    }
}
