package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiException;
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
 * The OsbClient `Diagnostics` client.
 */
public final class Diagnostics {
    private final DiagnosticsAPI api;

    /**
     * Creates a Diagnostics OsbClient.
     *
     * @param api the Diagnostics API
     */
    public Diagnostics(DiagnosticsAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Diagnostics` client.
     *
     * @param value the value to test
     * @return true when the value is a `Diagnostics` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Diagnostics;
    }

    /**
     * Diagnostics for the beatmap model
     *
     * @param beatmap The beatmap model.
     *
     * @return Diagnostics for the beatmap model
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseBeatmap(Beatmap beatmap) throws ApiException {
        return diagnoseBeatmap(DiagnoseBeatmapOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Diagnostics for the beatmap model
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
     * Diagnostics for an `.osb` storyboard
     *
     * @param text The text payload.
     *
     * @return Diagnostics for an `.osb` storyboard
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseOsb(String text) throws ApiException {
        return diagnoseOsb(TextOptions.builder().text(text).build());
    }

    /**
     * Diagnostics for an `.osb` storyboard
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
     * Diagnostics for an `.osu` beatmap
     *
     * @param text The text payload.
     *
     * @return Diagnostics for an `.osu` beatmap
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseOsu(String text) throws ApiException {
        return diagnoseOsu(TextOptions.builder().text(text).build());
    }

    /**
     * Diagnostics for an `.osu` beatmap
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
     * Diagnostics for the storyboard model
     *
     * @param storyboard The storyboard model.
     *
     * @return Diagnostics for the storyboard model
     */
    public moe.tochi.osbtk.model.DiagnosticReport diagnoseStoryboard(Storyboard storyboard) throws ApiException {
        return diagnoseStoryboard(DiagnoseStoryboardOptions.builder().storyboard(storyboard).build());
    }

    /**
     * Diagnostics for the storyboard model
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
