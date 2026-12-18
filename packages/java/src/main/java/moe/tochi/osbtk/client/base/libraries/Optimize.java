package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.OptimizeAPI;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.OptimizeOptions;
import moe.tochi.osbtk.model.OptimizeOsuRequest;
import moe.tochi.osbtk.model.OptimizeOsuResult;
import moe.tochi.osbtk.model.OptimizeRequest;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.OptimizeStoryboardRequest;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.client.OptimizeOsuOptions;
import moe.tochi.osbtk.client.OptimizeRequestOptions;
import moe.tochi.osbtk.client.OptimizeStoryboardOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Optimize` base client.
 */
public abstract class Optimize {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param text The `.osb` storyboard text.
     * @param options The optimization options.
     *
     * @return The optimized `.osb` text and stats
     */
    public static moe.tochi.osbtk.model.OptimizeResult optimizeOsb(String text, OptimizeOptions options) throws ApiException {
        return optimizeOsb(OptimizeRequestOptions.builder().text(text).options(options).build());
    }

    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param text The `.osb` storyboard text.
     * @param options The optimization options.
     * @param moreOptions A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The optimized `.osb` text and stats
     */
    public static moe.tochi.osbtk.model.OptimizeResult optimizeOsb(String text, OptimizeOptions options, OptimizeRequestOptions.Builder moreOptions) throws ApiException {
        return optimizeOsb(moreOptions.text(text).options(options).build());
    }

    /**
     * Optimize .osb storyboard text and return the rewritten text with statistics.
     *
     * @param options An `.osb` optimization request.
     *
     * @return The optimized `.osb` text and stats
     */
    public static moe.tochi.osbtk.model.OptimizeResult optimizeOsb(OptimizeRequestOptions options) throws ApiException {
        return new OptimizeAPI(configuration()).optimizeOsb(new OptimizeRequest()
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
    public static moe.tochi.osbtk.model.OptimizeOsuResult optimizeOsu(String text) throws ApiException {
        return optimizeOsu(OptimizeOsuOptions.builder().text(text).build());
    }

    /**
     * Remove duplicate or unnecessary timing points from .osu text and return statistics.
     *
     * @param options An `.osu` optimization request.
     *
     * @return The optimized `.osu` text and stats
     */
    public static moe.tochi.osbtk.model.OptimizeOsuResult optimizeOsu(OptimizeOsuOptions options) throws ApiException {
        return new OptimizeAPI(configuration()).optimizeOsu(new OptimizeOsuRequest()
            .text(options.text));
    }

    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     * @param options The optimization options.
     *
     * @return The optimized `.osb` text and stats
     */
    public static moe.tochi.osbtk.model.OptimizeResult optimizeStoryboard(Storyboard storyboard, OptimizeOptions options) throws ApiException {
        return optimizeStoryboard(OptimizeStoryboardOptions.builder().storyboard(storyboard).options(options).build());
    }

    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     * @param options The optimization options.
     * @param moreOptions A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The optimized `.osb` text and stats
     */
    public static moe.tochi.osbtk.model.OptimizeResult optimizeStoryboard(Storyboard storyboard, OptimizeOptions options, OptimizeStoryboardOptions.Builder moreOptions) throws ApiException {
        return optimizeStoryboard(moreOptions.storyboard(storyboard).options(options).build());
    }

    /**
     * Optimize a storyboard model and return the rewritten .osb text with statistics.
     *
     * @param options A live-model optimization/export request.
     *
     * @return The optimized `.osb` text and stats
     */
    public static moe.tochi.osbtk.model.OptimizeResult optimizeStoryboard(OptimizeStoryboardOptions options) throws ApiException {
        return new OptimizeAPI(configuration()).optimizeStoryboard(new OptimizeStoryboardRequest()
            .exportSettings(options.exportSettings)
            .options(options.options)
            .storyboard(options.storyboard));
    }
}
