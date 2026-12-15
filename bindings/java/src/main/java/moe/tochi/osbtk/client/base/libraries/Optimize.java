package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.OptimizeAPI;
import moe.tochi.osbtk.model.ExportOsbRequest;
import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.ExportStoryboardRequest;
import moe.tochi.osbtk.model.OptimizeOptionsInput;
import moe.tochi.osbtk.model.OptimizeOsuRequest;
import moe.tochi.osbtk.model.OptimizeOsuResult;
import moe.tochi.osbtk.model.OptimizeRequest;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.OptimizeStoryboardRequest;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.client.ExportOsbOptions;
import moe.tochi.osbtk.client.ExportStoryboardOptions;
import moe.tochi.osbtk.client.OptimizeOptions;
import moe.tochi.osbtk.client.OptimizeOsuOptions;
import moe.tochi.osbtk.client.OptimizeStoryboardOptions;
import java.util.List;

/**
 * The abstract OsbClient `Optimize` base client.
 */
public abstract class Optimize implements AutoCloseable {
    private final OptimizeAPI api;

    /**
     * Creates a Optimize base client.
     *
     * @param api the Optimize API
     */
    protected Optimize(OptimizeAPI api) {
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
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     *
     * @return The exported `.osb` text
     */
    public String exportOsb(String text) throws ApiException {
        return exportOsb(ExportOsbOptions.builder().text(text).build());
    }

    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param text The `.osb` storyboard text to re-export.
     * @param exportSettings Optional writer/export settings.
     *
     * @return The exported `.osb` text
     */
    public String exportOsb(String text, ExportSettingsInput exportSettings) throws ApiException {
        return exportOsb(ExportOsbOptions.builder().text(text).exportSettings(exportSettings).build());
    }

    /**
     * Re-export .osb storyboard text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @return The exported `.osb` text
     */
    public String exportOsb(ExportOsbOptions options) throws ApiException {
        return api.exportOsb(new ExportOsbRequest()
            .exportSettings(options.exportSettings)
            .text(options.text)).getValue();
    }

    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     *
     * @return The exported `.osb` text
     */
    public String exportStoryboard(Storyboard storyboard) throws ApiException {
        return exportStoryboard(ExportStoryboardOptions.builder().storyboard(storyboard).build());
    }

    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param storyboard The storyboard model to export.
     * @param exportSettings Optional writer/export settings.
     *
     * @return The exported `.osb` text
     */
    public String exportStoryboard(Storyboard storyboard, ExportSettingsInput exportSettings) throws ApiException {
        return exportStoryboard(ExportStoryboardOptions.builder().storyboard(storyboard).exportSettings(exportSettings).build());
    }

    /**
     * Export a storyboard model to .osb text using the requested writer settings.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @return The exported `.osb` text
     */
    public String exportStoryboard(ExportStoryboardOptions options) throws ApiException {
        return api.exportStoryboard(new ExportStoryboardRequest()
            .exportSettings(options.exportSettings)
            .storyboard(options.storyboard)).getValue();
    }

    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options The optimization options.
     * @param text The `.osb` storyboard text.
     *
     * @return The optimized `.osb` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeResult optimizeOsb(OptimizeOptionsInput options, String text) throws ApiException {
        return optimizeOsb(OptimizeOptions.builder().options(options).text(text).build());
    }

    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options The optimization options.
     * @param text The `.osb` storyboard text.
     * @param exportSettings Optional writer/export settings for the optimized `.osb` text.
     *
     * @return The optimized `.osb` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeResult optimizeOsb(OptimizeOptionsInput options, String text, ExportSettingsInput exportSettings) throws ApiException {
        return optimizeOsb(OptimizeOptions.builder().options(options).text(text).exportSettings(exportSettings).build());
    }

    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options An `.osb` optimization request.
     *
     * @return The optimized `.osb` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeResult optimizeOsb(OptimizeOptions options) throws ApiException {
        return api.optimizeOsb(new OptimizeRequest()
            .exportSettings(options.exportSettings)
            .options(options.options)
            .text(options.text));
    }

    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * @param text The `.osu` beatmap text.
     *
     * @return The optimized `.osu` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeOsuResult optimizeOsu(String text) throws ApiException {
        return optimizeOsu(OptimizeOsuOptions.builder().text(text).build());
    }

    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * @param options An `.osu` optimization request.
     *
     * @return The optimized `.osu` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeOsuResult optimizeOsu(OptimizeOsuOptions options) throws ApiException {
        return api.optimizeOsu(new OptimizeOsuRequest()
            .text(options.text));
    }

    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options The optimization options.
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     *
     * @return The optimized `.osb` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeResult optimizeStoryboard(OptimizeOptionsInput options, Storyboard storyboard) throws ApiException {
        return optimizeStoryboard(OptimizeStoryboardOptions.builder().options(options).storyboard(storyboard).build());
    }

    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options The optimization options.
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     * @param exportSettings Optional writer/export settings for the optimized `.osb` text.
     *
     * @return The optimized `.osb` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeResult optimizeStoryboard(OptimizeOptionsInput options, Storyboard storyboard, ExportSettingsInput exportSettings) throws ApiException {
        return optimizeStoryboard(OptimizeStoryboardOptions.builder().options(options).storyboard(storyboard).exportSettings(exportSettings).build());
    }

    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options A live-model optimization/export request.
     *
     * @return The optimized `.osb` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeResult optimizeStoryboard(OptimizeStoryboardOptions options) throws ApiException {
        return api.optimizeStoryboard(new OptimizeStoryboardRequest()
            .exportSettings(options.exportSettings)
            .options(options.options)
            .storyboard(options.storyboard));
    }
}
