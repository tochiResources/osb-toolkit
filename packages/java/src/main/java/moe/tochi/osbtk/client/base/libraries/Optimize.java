package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.OptimizeAPI;
import moe.tochi.osbtk.model.ChannelKeyframe;
import moe.tochi.osbtk.model.CommandSampling;
import moe.tochi.osbtk.model.EasingBake;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.KeyframeSampling;
import moe.tochi.osbtk.model.KeyframesResult;
import moe.tochi.osbtk.model.MotionSmoothing;
import moe.tochi.osbtk.model.OptimizeOptions;
import moe.tochi.osbtk.model.OptimizeOsuRequest;
import moe.tochi.osbtk.model.OptimizeOsuResult;
import moe.tochi.osbtk.model.OptimizeReduceCommandsRequest;
import moe.tochi.osbtk.model.OptimizeReduceCommandsResult;
import moe.tochi.osbtk.model.OptimizeReduceKeyframesRequest;
import moe.tochi.osbtk.model.OptimizeRequest;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.OptimizeSmoothKeyframesRequest;
import moe.tochi.osbtk.model.OptimizeStoryboardRequest;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.client.OptimizeOsuOptions;
import moe.tochi.osbtk.client.OptimizeReduceCommandsOptions;
import moe.tochi.osbtk.client.OptimizeReduceKeyframesOptions;
import moe.tochi.osbtk.client.OptimizeRequestOptions;
import moe.tochi.osbtk.client.OptimizeSmoothKeyframesOptions;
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

    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * @return The reduced storyboard and counts
     */
    public static moe.tochi.osbtk.model.OptimizeReduceCommandsResult reduceCommands() throws ApiException {
        return reduceCommands(OptimizeReduceCommandsOptions.builder().build());
    }

    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * @param storyboard The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.
     *
     * @return The reduced storyboard and counts
     */
    public static moe.tochi.osbtk.model.OptimizeReduceCommandsResult reduceCommands(Storyboard storyboard) throws ApiException {
        return reduceCommands(OptimizeReduceCommandsOptions.builder().storyboard(storyboard).build());
    }

    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * @param storyboard The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.
     * @param sampling The per-kind sampling (the generate defaults when absent).
     *
     * @return The reduced storyboard and counts
     */
    public static moe.tochi.osbtk.model.OptimizeReduceCommandsResult reduceCommands(Storyboard storyboard, CommandSampling sampling) throws ApiException {
        return reduceCommands(OptimizeReduceCommandsOptions.builder().storyboard(storyboard).sampling(sampling).build());
    }

    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * @param storyboard The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.
     * @param sampling The per-kind sampling (the generate defaults when absent).
     * @param timeStep The sample step in milliseconds when the sampling sets none (default `16`).
     *
     * @return The reduced storyboard and counts
     */
    public static moe.tochi.osbtk.model.OptimizeReduceCommandsResult reduceCommands(Storyboard storyboard, CommandSampling sampling, Double timeStep) throws ApiException {
        return reduceCommands(OptimizeReduceCommandsOptions.builder().storyboard(storyboard).sampling(sampling).timeStep(timeStep).build());
    }

    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * @param storyboard The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.
     * @param sampling The per-kind sampling (the generate defaults when absent).
     * @param timeStep The sample step in milliseconds when the sampling sets none (default `16`).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The reduced storyboard and counts
     */
    public static moe.tochi.osbtk.model.OptimizeReduceCommandsResult reduceCommands(Storyboard storyboard, CommandSampling sampling, Double timeStep, OptimizeReduceCommandsOptions.Builder options) throws ApiException {
        return reduceCommands(options.storyboard(storyboard).sampling(sampling).timeStep(timeStep).build());
    }

    /**
     * Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
     *
     * @param options `Optimize.reduceCommands`: resample and simplify an existing storyboard's commands with the generate sampling (per kind; loops and triggers kept).
     *
     * @return The reduced storyboard and counts
     */
    public static moe.tochi.osbtk.model.OptimizeReduceCommandsResult reduceCommands(OptimizeReduceCommandsOptions options) throws ApiException {
        return new OptimizeAPI(configuration()).reduceCommands(new OptimizeReduceCommandsRequest()
            .detectLoops(options.detectLoops)
            .easingBake(options.easingBake)
            .exportSettings(options.exportSettings)
            .sampling(options.sampling)
            .storyboard(options.storyboard)
            .text(options.text)
            .timeStep(options.timeStep));
    }

    /**
     * Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
     *
     * @param keyframes The keyframes (any number of value components).
     *
     * @return The reduced keyframes
     */
    public static moe.tochi.osbtk.model.KeyframesResult reduceKeyframes(List<ChannelKeyframe> keyframes) throws ApiException {
        return reduceKeyframes(OptimizeReduceKeyframesOptions.builder().keyframes(keyframes).build());
    }

    /**
     * Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
     *
     * @param keyframes The keyframes (any number of value components).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The reduced keyframes
     */
    public static moe.tochi.osbtk.model.KeyframesResult reduceKeyframes(List<ChannelKeyframe> keyframes, OptimizeReduceKeyframesOptions.Builder options) throws ApiException {
        return reduceKeyframes(options.keyframes(keyframes).build());
    }

    /**
     * Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
     *
     * @param options `Optimize.reduceKeyframes`: simplify a keyframe list on its own.
     *
     * @return The reduced keyframes
     */
    public static moe.tochi.osbtk.model.KeyframesResult reduceKeyframes(OptimizeReduceKeyframesOptions options) throws ApiException {
        return new OptimizeAPI(configuration()).reduceKeyframes(new OptimizeReduceKeyframesRequest()
            .easingBake(options.easingBake)
            .keyframes(options.keyframes)
            .sampling(options.sampling));
    }

    /**
     * Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
     *
     * @param keyframes The keyframes (any number of value components).
     *
     * @return The smoothed keyframes
     */
    public static moe.tochi.osbtk.model.KeyframesResult smoothKeyframes(List<ChannelKeyframe> keyframes) throws ApiException {
        return smoothKeyframes(OptimizeSmoothKeyframesOptions.builder().keyframes(keyframes).build());
    }

    /**
     * Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
     *
     * @param keyframes The keyframes (any number of value components).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The smoothed keyframes
     */
    public static moe.tochi.osbtk.model.KeyframesResult smoothKeyframes(List<ChannelKeyframe> keyframes, OptimizeSmoothKeyframesOptions.Builder options) throws ApiException {
        return smoothKeyframes(options.keyframes(keyframes).build());
    }

    /**
     * Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
     *
     * @param options `Optimize.smoothKeyframes`: remove jitter from a keyframe list without reducing it.
     *
     * @return The smoothed keyframes
     */
    public static moe.tochi.osbtk.model.KeyframesResult smoothKeyframes(OptimizeSmoothKeyframesOptions options) throws ApiException {
        return new OptimizeAPI(configuration()).smoothKeyframes(new OptimizeSmoothKeyframesRequest()
            .easingBake(options.easingBake)
            .keyframes(options.keyframes)
            .smoothing(options.smoothing));
    }
}
