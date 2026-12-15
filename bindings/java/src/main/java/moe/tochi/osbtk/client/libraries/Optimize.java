package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiException;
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
     * A direct `.osb` export request from raw text.
     *
     * @param text The `.osb` storyboard text to re-export.
     *
     * @return The exported `.osb` text
     */
    public String exportOsb(String text) throws ApiException {
        return exportOsb(ExportOsbOptions.builder().text(text).build());
    }

    /**
     * A direct `.osb` export request from raw text.
     *
     * @param text The `.osb` storyboard text to re-export.
     * @param export Optional writer/export settings.
     *
     * @return The exported `.osb` text
     */
    public String exportOsb(String text, ExportSettingsInput export) throws ApiException {
        return exportOsb(ExportOsbOptions.builder().text(text).export(export).build());
    }

    /**
     * A direct `.osb` export request from raw text.
     *
     * @param options A direct `.osb` export request from raw text.
     *
     * @return The exported `.osb` text
     */
    public String exportOsb(ExportOsbOptions options) throws ApiException {
        return api.exportOsb(new ExportOsbRequest()
            .export(options.export)
            .text(options.text)).getValue();
    }

    /**
     * A direct `.osb` export request from a storyboard model.
     *
     * @param storyboard The storyboard model to export.
     *
     * @return The exported `.osb` text
     */
    public String exportStoryboard(Storyboard storyboard) throws ApiException {
        return exportStoryboard(ExportStoryboardOptions.builder().storyboard(storyboard).build());
    }

    /**
     * A direct `.osb` export request from a storyboard model.
     *
     * @param storyboard The storyboard model to export.
     * @param export Optional writer/export settings.
     *
     * @return The exported `.osb` text
     */
    public String exportStoryboard(Storyboard storyboard, ExportSettingsInput export) throws ApiException {
        return exportStoryboard(ExportStoryboardOptions.builder().storyboard(storyboard).export(export).build());
    }

    /**
     * A direct `.osb` export request from a storyboard model.
     *
     * @param options A direct `.osb` export request from a storyboard model.
     *
     * @return The exported `.osb` text
     */
    public String exportStoryboard(ExportStoryboardOptions options) throws ApiException {
        return api.exportStoryboard(new ExportStoryboardRequest()
            .export(options.export)
            .storyboard(options.storyboard)).getValue();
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
     * @param options The optimization options.
     * @param text The `.osb` storyboard text.
     * @param export Optional writer/export settings for the optimized `.osb` text.
     *
     * @return The optimized `.osb` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeResult optimizeOsb(OptimizeOptionsInput options, String text, ExportSettingsInput export) throws ApiException {
        return optimizeOsb(OptimizeOptions.builder().options(options).text(text).export(export).build());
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
            .export(options.export)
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
     * @param options The optimization options.
     * @param storyboard The storyboard model (`Generator.storyboard` shape).
     * @param export Optional writer/export settings for the optimized `.osb` text.
     *
     * @return The optimized `.osb` text and stats
     */
    public moe.tochi.osbtk.model.OptimizeResult optimizeStoryboard(OptimizeOptionsInput options, Storyboard storyboard, ExportSettingsInput export) throws ApiException {
        return optimizeStoryboard(OptimizeStoryboardOptions.builder().options(options).storyboard(storyboard).export(export).build());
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
            .export(options.export)
            .options(options.options)
            .storyboard(options.storyboard));
    }
}
