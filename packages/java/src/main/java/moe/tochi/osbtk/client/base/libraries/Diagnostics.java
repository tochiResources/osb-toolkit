package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.DiagnosticsAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.DiagnoseBeatmapRequest;
import moe.tochi.osbtk.model.DiagnoseStoryboardRequest;
import moe.tochi.osbtk.model.DiagnosticReport;
import moe.tochi.osbtk.model.FrameStatsOptions;
import moe.tochi.osbtk.model.FrameStatsRequest;
import moe.tochi.osbtk.model.FrameStatsResult;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TextRequest;
import moe.tochi.osbtk.client.DiagnoseBeatmapOptions;
import moe.tochi.osbtk.client.DiagnoseStoryboardOptions;
import moe.tochi.osbtk.client.FrameStatsRequestOptions;
import moe.tochi.osbtk.client.TextRequestOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Diagnostics` base client.
 */
public abstract class Diagnostics {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param beatmap The beatmap model.
     *
     * @return Diagnostics for the beatmap model
     */
    public static moe.tochi.osbtk.model.DiagnosticReport diagnoseBeatmap(Beatmap beatmap) throws ApiException {
        return diagnoseBeatmap(DiagnoseBeatmapOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param options A diagnostics request for the beatmap model.
     *
     * @return Diagnostics for the beatmap model
     */
    public static moe.tochi.osbtk.model.DiagnosticReport diagnoseBeatmap(DiagnoseBeatmapOptions options) throws ApiException {
        return new DiagnosticsAPI(configuration()).diagnoseBeatmap(new DiagnoseBeatmapRequest()
            .beatmap(options.beatmap));
    }

    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param text The text payload.
     *
     * @return Diagnostics for an `.osb` storyboard
     */
    public static moe.tochi.osbtk.model.DiagnosticReport diagnoseOsb(String text) throws ApiException {
        return diagnoseOsb(TextRequestOptions.builder().text(text).build());
    }

    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return Diagnostics for an `.osb` storyboard
     */
    public static moe.tochi.osbtk.model.DiagnosticReport diagnoseOsb(TextRequestOptions options) throws ApiException {
        return new DiagnosticsAPI(configuration()).diagnoseOsb(new TextRequest()
            .text(options.text));
    }

    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param text The text payload.
     *
     * @return Diagnostics for an `.osu` beatmap
     */
    public static moe.tochi.osbtk.model.DiagnosticReport diagnoseOsu(String text) throws ApiException {
        return diagnoseOsu(TextRequestOptions.builder().text(text).build());
    }

    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return Diagnostics for an `.osu` beatmap
     */
    public static moe.tochi.osbtk.model.DiagnosticReport diagnoseOsu(TextRequestOptions options) throws ApiException {
        return new DiagnosticsAPI(configuration()).diagnoseOsu(new TextRequest()
            .text(options.text));
    }

    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param storyboard The storyboard model.
     *
     * @return Diagnostics for the storyboard model
     */
    public static moe.tochi.osbtk.model.DiagnosticReport diagnoseStoryboard(Storyboard storyboard) throws ApiException {
        return diagnoseStoryboard(DiagnoseStoryboardOptions.builder().storyboard(storyboard).build());
    }

    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param options A diagnostics request for the storyboard model.
     *
     * @return Diagnostics for the storyboard model
     */
    public static moe.tochi.osbtk.model.DiagnosticReport diagnoseStoryboard(DiagnoseStoryboardOptions options) throws ApiException {
        return new DiagnosticsAPI(configuration()).diagnoseStoryboard(new DiagnoseStoryboardRequest()
            .storyboard(options.storyboard));
    }

    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * @param storyboard The storyboard model.
     *
     * @return The worst frames and the frame-load findings
     */
    public static moe.tochi.osbtk.model.FrameStatsResult frameStats(Storyboard storyboard) throws ApiException {
        return frameStats(FrameStatsRequestOptions.builder().storyboard(storyboard).build());
    }

    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * @param storyboard The storyboard model.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The worst frames and the frame-load findings
     */
    public static moe.tochi.osbtk.model.FrameStatsResult frameStats(Storyboard storyboard, FrameStatsRequestOptions.Builder options) throws ApiException {
        return frameStats(options.storyboard(storyboard).build());
    }

    /**
     * Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
     *
     * @param options A frame-load analysis request for the storyboard model.
     *
     * @return The worst frames and the frame-load findings
     */
    public static moe.tochi.osbtk.model.FrameStatsResult frameStats(FrameStatsRequestOptions options) throws ApiException {
        return new DiagnosticsAPI(configuration()).frameStats(new FrameStatsRequest()
            .options(options.options)
            .storyboard(options.storyboard));
    }
}
