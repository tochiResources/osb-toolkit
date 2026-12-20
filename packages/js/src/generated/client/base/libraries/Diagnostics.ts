import type { Configuration } from '../../../runtime';
import { DiagnosticsAPI } from '../../../api/diagnostics/DiagnosticsAPI';
import { syncBridgeCall } from '../../../bridge';
import type { Beatmap } from '../../../models/beatmap/Beatmap';
import type { DiagnosticReport } from '../../../models/diagnostics/DiagnosticReport';
import type { FrameStatsResult } from '../../../models/api/diagnostics/FrameStatsResult';
import type { Storyboard } from '../../../models/storyboard/Storyboard';
import { DiagnoseBeatmapRequestToJSON } from '../../../models/api/diagnostics/DiagnoseBeatmapRequest';
import { DiagnoseStoryboardRequestToJSON } from '../../../models/api/diagnostics/DiagnoseStoryboardRequest';
import { DiagnosticReportFromJSON } from '../../../models/diagnostics/DiagnosticReport';
import { FrameStatsRequestToJSON } from '../../../models/api/diagnostics/FrameStatsRequest';
import { FrameStatsResultFromJSON } from '../../../models/api/diagnostics/FrameStatsResult';
import { TextRequestToJSON } from '../../../models/api/text/TextRequest';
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
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * Synchronous variant of `diagnoseBeatmap`.
     *
     * @param beatmap The beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    static diagnoseBeatmapSync(beatmap: Beatmap): DiagnosticReport;
    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * Synchronous variant of `diagnoseBeatmap`.
     *
     * @param options A diagnostics request for the beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    static diagnoseBeatmapSync(options: DiagnoseBeatmapOptions): DiagnosticReport;
    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * Synchronous variant of `diagnoseBeatmap`.
     *
     * @param options A diagnostics request for the beatmap model.
     *
     * @returns Diagnostics for the beatmap model
     */
    static diagnoseBeatmapSync(...args: unknown[]): DiagnosticReport {
        const options: DiagnoseBeatmapOptions =
            args.length === 1 && isDiagnoseBeatmapOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ beatmap: args[0] } as DiagnoseBeatmapOptions)
            : (() => {
                  throw new TypeError(`diagnoseBeatmap: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Diagnostics.diagnoseBeatmap', DiagnoseBeatmapRequestToJSON(options), DiagnosticReportFromJSON);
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
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * Synchronous variant of `diagnoseOsb`.
     *
     * @param text The text payload.
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    static diagnoseOsbSync(text: string): DiagnosticReport;
    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * Synchronous variant of `diagnoseOsb`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    static diagnoseOsbSync(options: TextRequestOptions): DiagnosticReport;
    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * Synchronous variant of `diagnoseOsb`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osb` storyboard
     */
    static diagnoseOsbSync(...args: unknown[]): DiagnosticReport {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`diagnoseOsb: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Diagnostics.diagnoseOsb', TextRequestToJSON(options), DiagnosticReportFromJSON);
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
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * Synchronous variant of `diagnoseOsu`.
     *
     * @param text The text payload.
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    static diagnoseOsuSync(text: string): DiagnosticReport;
    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * Synchronous variant of `diagnoseOsu`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    static diagnoseOsuSync(options: TextRequestOptions): DiagnosticReport;
    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * Synchronous variant of `diagnoseOsu`.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns Diagnostics for an `.osu` beatmap
     */
    static diagnoseOsuSync(...args: unknown[]): DiagnosticReport {
        const options: TextRequestOptions =
            args.length === 1 && isTextRequestOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextRequestOptions)
            : (() => {
                  throw new TypeError(`diagnoseOsu: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Diagnostics.diagnoseOsu', TextRequestToJSON(options), DiagnosticReportFromJSON);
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

    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * Synchronous variant of `diagnoseStoryboard`.
     *
     * @param storyboard The storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    static diagnoseStoryboardSync(storyboard: Storyboard): DiagnosticReport;
    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * Synchronous variant of `diagnoseStoryboard`.
     *
     * @param options A diagnostics request for the storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    static diagnoseStoryboardSync(options: DiagnoseStoryboardOptions): DiagnosticReport;
    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * Synchronous variant of `diagnoseStoryboard`.
     *
     * @param options A diagnostics request for the storyboard model.
     *
     * @returns Diagnostics for the storyboard model
     */
    static diagnoseStoryboardSync(...args: unknown[]): DiagnosticReport {
        const options: DiagnoseStoryboardOptions =
            args.length === 1 && isDiagnoseStoryboardOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ storyboard: args[0] } as DiagnoseStoryboardOptions)
            : (() => {
                  throw new TypeError(`diagnoseStoryboard: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Diagnostics.diagnoseStoryboard', DiagnoseStoryboardRequestToJSON(options), DiagnosticReportFromJSON);
    }

    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * @param storyboard The storyboard model.
     *
     * @returns The worst frames and the frame-load findings
     */
    static async frameStats(storyboard: Storyboard): Promise<FrameStatsResult>;
    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * @param storyboard The storyboard model.
     * @param options The remaining options (`options`).
     *
     * @returns The worst frames and the frame-load findings
     */
    static async frameStats(storyboard: Storyboard, options?: Omit<FrameStatsRequestOptions, 'storyboard'>): Promise<FrameStatsResult>;
    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * @param options A frame-load analysis request for the storyboard model.
     *
     * @returns The worst frames and the frame-load findings
     */
    static async frameStats(options: FrameStatsRequestOptions): Promise<FrameStatsResult>;
    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * @param options A frame-load analysis request for the storyboard model.
     *
     * @returns The worst frames and the frame-load findings
     */
    static async frameStats(...args: unknown[]): Promise<FrameStatsResult> {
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
        return new DiagnosticsAPI(this.configuration).frameStats(options);
    }

    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * Synchronous variant of `frameStats`.
     *
     * @param storyboard The storyboard model.
     *
     * @returns The worst frames and the frame-load findings
     */
    static frameStatsSync(storyboard: Storyboard): FrameStatsResult;
    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * Synchronous variant of `frameStats`.
     *
     * @param storyboard The storyboard model.
     * @param options The remaining options (`options`).
     *
     * @returns The worst frames and the frame-load findings
     */
    static frameStatsSync(storyboard: Storyboard, options?: Omit<FrameStatsRequestOptions, 'storyboard'>): FrameStatsResult;
    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * Synchronous variant of `frameStats`.
     *
     * @param options A frame-load analysis request for the storyboard model.
     *
     * @returns The worst frames and the frame-load findings
     */
    static frameStatsSync(options: FrameStatsRequestOptions): FrameStatsResult;
    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * Synchronous variant of `frameStats`.
     *
     * @param options A frame-load analysis request for the storyboard model.
     *
     * @returns The worst frames and the frame-load findings
     */
    static frameStatsSync(...args: unknown[]): FrameStatsResult {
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
        return syncBridgeCall(this.configuration, 'Diagnostics.frameStats', FrameStatsRequestToJSON(options), FrameStatsResultFromJSON);
    }
}
