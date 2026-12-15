package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.DiagnosticsAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.DiagnoseBeatmapRequest;
import moe.tochi.osbtk.model.DiagnoseStoryboardRequest;
import moe.tochi.osbtk.model.DiagnosticReport;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TextRequest;
import moe.tochi.osbtk.client.DiagnoseBeatmapOptions;
import moe.tochi.osbtk.client.DiagnoseStoryboardOptions;
import moe.tochi.osbtk.client.TextOptions;
import java.util.List;

/**
 * The abstract OsbClient `Diagnostics` base client.
 */
public abstract class Diagnostics implements AutoCloseable {
    private final DiagnosticsAPI api;

    /**
     * Creates a Diagnostics base client.
     *
     * @param api the Diagnostics API
     */
    protected Diagnostics(DiagnosticsAPI api) {
        this.api = api;
    }

    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
    }

    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param beatmap The beatmap model.
     *
     * @return Diagnostics for the beatmap model
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseBeatmap(Beatmap beatmap) throws ApiException {
        return diagnoseBeatmap(DiagnoseBeatmapOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Diagnose a beatmap model for timing, structure and metadata issues.
     *
     * @param options A diagnostics request for the beatmap model.
     *
     * @return Diagnostics for the beatmap model
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseBeatmap(DiagnoseBeatmapOptions options) throws ApiException {
        return api.diagnoseBeatmap(new DiagnoseBeatmapRequest()
            .beatmap(options.beatmap));
    }

    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param text The text payload.
     *
     * @return Diagnostics for an `.osb` storyboard
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseOsb(String text) throws ApiException {
        return diagnoseOsb(TextOptions.builder().text(text).build());
    }

    /**
     * Diagnose .osb storyboard text for parse and authoring issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return Diagnostics for an `.osb` storyboard
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseOsb(TextOptions options) throws ApiException {
        return api.diagnoseOsb(new TextRequest()
            .text(options.text));
    }

    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param text The text payload.
     *
     * @return Diagnostics for an `.osu` beatmap
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseOsu(String text) throws ApiException {
        return diagnoseOsu(TextOptions.builder().text(text).build());
    }

    /**
     * Diagnose .osu beatmap text for timing and structure issues.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return Diagnostics for an `.osu` beatmap
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseOsu(TextOptions options) throws ApiException {
        return api.diagnoseOsu(new TextRequest()
            .text(options.text));
    }

    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param storyboard The storyboard model.
     *
     * @return Diagnostics for the storyboard model
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseStoryboard(Storyboard storyboard) throws ApiException {
        return diagnoseStoryboard(DiagnoseStoryboardOptions.builder().storyboard(storyboard).build());
    }

    /**
     * Diagnose a storyboard model for command, timing and overlap issues.
     *
     * @param options A diagnostics request for the storyboard model.
     *
     * @return Diagnostics for the storyboard model
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseStoryboard(DiagnoseStoryboardOptions options) throws ApiException {
        return api.diagnoseStoryboard(new DiagnoseStoryboardRequest()
            .storyboard(options.storyboard));
    }
}
