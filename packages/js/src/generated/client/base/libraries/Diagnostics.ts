import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { DiagnosticsAPI } from '../../../api/diagnostics/DiagnosticsAPI';
import type { Beatmap } from '../../../models/beatmap/Beatmap';
import type { DiagnosticReport } from '../../../models/diagnostics/DiagnosticReport';
import type { FrameStatsResult } from '../../../models/api/diagnostics/FrameStatsResult';
import type { Storyboard } from '../../../models/storyboard/Storyboard';
import type { DiagnoseBeatmapOptions, DiagnoseStoryboardOptions, FrameStatsRequestOptions, TextRequestOptions } from '../../options';
import { isDiagnoseBeatmapOptions, isDiagnoseStoryboardOptions, isFrameStatsRequestOptions, isTextRequestOptions } from '../../options';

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
    static diagnoseBeatmap(beatmap: Beatmap): DiagnosticReport;
    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param options A diagnostics request for the beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    static diagnoseBeatmap(options: DiagnoseBeatmapOptions): DiagnosticReport;
    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param options A diagnostics request for the beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    static diagnoseBeatmap(...args: unknown[]): DiagnosticReport {
        const options: DiagnoseBeatmapOptions =
            args.length === 1 && isDiagnoseBeatmapOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ beatmap: args[0] } as DiagnoseBeatmapOptions)
            : (() => {
                  throw new TypeError(`diagnoseBeatmap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DiagnosticsAPI(this.configuration).diagnoseBeatmap(options));
    }

    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param text The text payload.
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    static diagnoseOsb(text: string): DiagnosticReport;
    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    static diagnoseOsb(options: TextRequestOptions): DiagnosticReport;
    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    static diagnoseOsb(...args: unknown[]): DiagnosticReport {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`diagnoseOsb: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DiagnosticsAPI(this.configuration).diagnoseOsb(options));
    }

    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param text The text payload.
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    static diagnoseOsu(text: string): DiagnosticReport;
    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    static diagnoseOsu(options: TextRequestOptions): DiagnosticReport;
    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    static diagnoseOsu(...args: unknown[]): DiagnosticReport {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`diagnoseOsu: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DiagnosticsAPI(this.configuration).diagnoseOsu(options));
    }

    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param storyboard The storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    static diagnoseStoryboard(storyboard: Storyboard): DiagnosticReport;
    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param options A diagnostics request for the storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    static diagnoseStoryboard(options: DiagnoseStoryboardOptions): DiagnosticReport;
    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param options A diagnostics request for the storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    static diagnoseStoryboard(...args: unknown[]): DiagnosticReport {
        const options: DiagnoseStoryboardOptions =
            args.length === 1 && isDiagnoseStoryboardOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ storyboard: args[0] } as DiagnoseStoryboardOptions)
            : (() => {
                  throw new TypeError(`diagnoseStoryboard: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DiagnosticsAPI(this.configuration).diagnoseStoryboard(options));
    }

    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * @param storyboard The storyboard model.
     *
     * @returns The worst frames and the frame-load findings
     */
    static frameStats(storyboard: Storyboard): FrameStatsResult;
    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * @param storyboard The storyboard model.
     * @param options The remaining options (`options`).
     *
     * @returns The worst frames and the frame-load findings
     */
    static frameStats(storyboard: Storyboard, options?: Omit<FrameStatsRequestOptions, 'storyboard'>): FrameStatsResult;
    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * @param options A frame-load analysis request for the storyboard model.
     *
     * @returns The worst frames and the frame-load findings
     */
    static frameStats(options: FrameStatsRequestOptions): FrameStatsResult;
    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * @param options A frame-load analysis request for the storyboard model.
     *
     * @returns The worst frames and the frame-load findings
     */
    static frameStats(...args: unknown[]): FrameStatsResult {
        const options: FrameStatsRequestOptions =
            args.length === 1 && isFrameStatsRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ storyboard: args[0] } as FrameStatsRequestOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), storyboard: args[0] } as FrameStatsRequestOptions)
            : (() => {
                  throw new TypeError(`frameStats: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new DiagnosticsAPI(this.configuration).frameStats(options));
    }
}
