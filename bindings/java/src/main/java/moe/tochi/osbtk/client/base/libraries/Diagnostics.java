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
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TextRequest;
import moe.tochi.osbtk.client.DiagnoseBeatmapOptions;
import moe.tochi.osbtk.client.DiagnoseStoryboardOptions;
import moe.tochi.osbtk.client.TextRequestOptions;
import java.util.List;

/**
 * The stateless OsbClient `Diagnostics` base client.
 */
public class Diagnostics {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Diagnostics` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static DiagnosticsAPI api() {
        return new DiagnosticsAPI(configuration());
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
        return api().diagnoseBeatmap(new DiagnoseBeatmapRequest()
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
        return api().diagnoseOsb(new TextRequest()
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
        return api().diagnoseOsu(new TextRequest()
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
        return api().diagnoseStoryboard(new DiagnoseStoryboardRequest()
            .storyboard(options.storyboard));
    }
}
