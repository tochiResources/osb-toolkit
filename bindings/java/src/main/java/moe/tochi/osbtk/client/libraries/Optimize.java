package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.OptimizeAPI;
import moe.tochi.osbtk.model.OptimizeOptionsInput;
import moe.tochi.osbtk.model.OptimizeOsuRequest;
import moe.tochi.osbtk.model.OptimizeOsuResult;
import moe.tochi.osbtk.model.OptimizeRequest;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.OptimizeStoryboardRequest;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.client.OptimizeOptions;
import moe.tochi.osbtk.client.OptimizeOsuOptions;
import moe.tochi.osbtk.client.OptimizeStoryboardOptions;
import java.util.List;

/**
 * The clean `Optimize` client.
 */
public final class Optimize {
    private final OptimizeAPI api;

    public Optimize(OptimizeAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Optimize;
    }

    /**
     * An `.osb` optimization request.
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
     * An `.osb` optimization request.
     *
     * @param options An `.osb` optimization request.
     *
     * @return The optimized `.osb` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeResult optimizeOsb(OptimizeOptions options) throws ApiException {
        return api.optimizeOsb(new OptimizeRequest()
            .options(options.options)
            .text(options.text));
    }

    /**
     * An `.osu` optimization request.
     *
     * @param text The `.osu` beatmap text.
     *
     * @return The optimized `.osu` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeOsuResult optimizeOsu(String text) throws ApiException {
        return optimizeOsu(OptimizeOsuOptions.builder().text(text).build());
    }

    /**
     * An `.osu` optimization request.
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
     * A live-model optimization/export request.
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
     * A live-model optimization/export request.
     *
     * @param options A live-model optimization/export request.
     *
     * @return The optimized `.osb` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeResult optimizeStoryboard(OptimizeStoryboardOptions options) throws ApiException {
        return api.optimizeStoryboard(new OptimizeStoryboardRequest()
            .options(options.options)
            .storyboard(options.storyboard));
    }
}
