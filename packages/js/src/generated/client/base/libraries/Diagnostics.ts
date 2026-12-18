import type { Configuration } from '../../../runtime';
import { DiagnosticsAPI } from '../../../api/diagnostics/DiagnosticsAPI';
import type { Beatmap } from '../../../models/beatmap/Beatmap';
import type { DiagnosticReport } from '../../../models/diagnostics/DiagnosticReport';
import type { Storyboard } from '../../../models/storyboard/Storyboard';
import type { DiagnoseBeatmapOptions, DiagnoseStoryboardOptions, TextRequestOptions } from '../../options';
import { isDiagnoseBeatmapOptions, isDiagnoseStoryboardOptions, isTextRequestOptions } from '../../options';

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
    static async diagnoseBeatmap(...args: unknown[]): Promise<DiagnosticReport> {
        const options: DiagnoseBeatmapOptions =
            args.length === 1 && isDiagnoseBeatmapOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ beatmap: args[0] } as DiagnoseBeatmapOptions)
            : (() => {
                  throw new TypeError(`diagnoseBeatmap: unsupported arguments`);
              })();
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
    static async diagnoseOsb(...args: unknown[]): Promise<DiagnosticReport> {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`diagnoseOsb: unsupported arguments`);
              })();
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
    static async diagnoseOsu(...args: unknown[]): Promise<DiagnosticReport> {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`diagnoseOsu: unsupported arguments`);
              })();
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
    static async diagnoseStoryboard(...args: unknown[]): Promise<DiagnosticReport> {
        const options: DiagnoseStoryboardOptions =
            args.length === 1 && isDiagnoseStoryboardOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ storyboard: args[0] } as DiagnoseStoryboardOptions)
            : (() => {
                  throw new TypeError(`diagnoseStoryboard: unsupported arguments`);
              })();
        return new DiagnosticsAPI(this.configuration).diagnoseStoryboard(options);
    }
}
