#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Optimize` base client.
/// </summary>
public abstract class Optimize
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Optimize` API client bound to the stateless native bridge.</summary>
    protected static OptimizeAPI Api =>
        new OptimizeAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text.</param>
    /// <param name="options">The optimization options.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeOsb(string text, Model.OptimizeOptions options) =>
        OptimizeOsb(new OptimizeRequestOptions { Text = text, Options = options });

    /// <summary>
    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text.</param>
    /// <param name="options">The optimization options.</param>
    /// <param name="moreOptions">The remaining options; the positional values above take precedence.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeOsb(string text, Model.OptimizeOptions options, OptimizeRequestOptions moreOptions)
    {
        moreOptions.Text = text;
        moreOptions.Options = options;
        return OptimizeOsb(moreOptions);
    }

    /// <summary>
    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    /// </summary>
    /// <param name="options">An `.osb` optimization request.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeOsb(OptimizeRequestOptions options) => Api.OptimizeOsb(new Model.OptimizeRequest(exportSettings: options.ExportSettings, options: options.Options, text: options.Text));

    /// <summary>
    /// Remove duplicate or unnecessary timing points from .osu text and return statistics.
    /// </summary>
    /// <param name="text">The `.osu` beatmap text.</param>
    /// <returns>The optimized `.osu` text and stats</returns>
    public static Model.OptimizeOsuResult OptimizeOsu(string text) =>
        OptimizeOsu(new OptimizeOsuOptions { Text = text });

    /// <summary>
    /// Remove duplicate or unnecessary timing points from .osu text and return statistics.
    /// </summary>
    /// <param name="options">An `.osu` optimization request.</param>
    /// <returns>The optimized `.osu` text and stats</returns>
    public static Model.OptimizeOsuResult OptimizeOsu(OptimizeOsuOptions options) => Api.OptimizeOsu(new Model.OptimizeOsuRequest(text: options.Text));

    /// <summary>
    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    /// </summary>
    /// <param name="storyboard">The storyboard model (`Generator.storyboard` shape).</param>
    /// <param name="options">The optimization options.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeStoryboard(Model.Storyboard storyboard, Model.OptimizeOptions options) =>
        OptimizeStoryboard(new OptimizeStoryboardOptions { Storyboard = storyboard, Options = options });

    /// <summary>
    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    /// </summary>
    /// <param name="storyboard">The storyboard model (`Generator.storyboard` shape).</param>
    /// <param name="options">The optimization options.</param>
    /// <param name="moreOptions">The remaining options; the positional values above take precedence.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeStoryboard(Model.Storyboard storyboard, Model.OptimizeOptions options, OptimizeStoryboardOptions moreOptions)
    {
        moreOptions.Storyboard = storyboard;
        moreOptions.Options = options;
        return OptimizeStoryboard(moreOptions);
    }

    /// <summary>
    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    /// </summary>
    /// <param name="options">A live-model optimization/export request.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeStoryboard(OptimizeStoryboardOptions options) => Api.OptimizeStoryboard(new Model.OptimizeStoryboardRequest(exportSettings: options.ExportSettings, options: options.Options, storyboard: options.Storyboard));

    /// <summary>
    /// Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
    /// </summary>
    /// <returns>The reduced storyboard and counts</returns>
    public static Model.OptimizeReduceCommandsResult ReduceCommands() =>
        ReduceCommands(new OptimizeReduceCommandsOptions {  });

    /// <summary>
    /// Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
    /// </summary>
    /// <param name="storyboard">The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.</param>
    /// <returns>The reduced storyboard and counts</returns>
    public static Model.OptimizeReduceCommandsResult ReduceCommands(Model.Storyboard storyboard) =>
        ReduceCommands(new OptimizeReduceCommandsOptions { Storyboard = storyboard });

    /// <summary>
    /// Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
    /// </summary>
    /// <param name="storyboard">The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.</param>
    /// <param name="sampling">The per-kind sampling (the generate defaults when absent).</param>
    /// <returns>The reduced storyboard and counts</returns>
    public static Model.OptimizeReduceCommandsResult ReduceCommands(Model.Storyboard storyboard, Model.CommandSampling sampling) =>
        ReduceCommands(new OptimizeReduceCommandsOptions { Storyboard = storyboard, Sampling = sampling });

    /// <summary>
    /// Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
    /// </summary>
    /// <param name="storyboard">The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.</param>
    /// <param name="sampling">The per-kind sampling (the generate defaults when absent).</param>
    /// <param name="timeStep">The sample step in milliseconds when the sampling sets none (default `16`).</param>
    /// <returns>The reduced storyboard and counts</returns>
    public static Model.OptimizeReduceCommandsResult ReduceCommands(Model.Storyboard storyboard, Model.CommandSampling sampling, double? timeStep) =>
        ReduceCommands(new OptimizeReduceCommandsOptions { Storyboard = storyboard, Sampling = sampling, TimeStep = timeStep });

    /// <summary>
    /// Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
    /// </summary>
    /// <param name="storyboard">The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call.</param>
    /// <param name="sampling">The per-kind sampling (the generate defaults when absent).</param>
    /// <param name="timeStep">The sample step in milliseconds when the sampling sets none (default `16`).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The reduced storyboard and counts</returns>
    public static Model.OptimizeReduceCommandsResult ReduceCommands(Model.Storyboard storyboard, Model.CommandSampling sampling, double? timeStep, OptimizeReduceCommandsOptions options)
    {
        options.Storyboard = storyboard;
        options.Sampling = sampling;
        options.TimeStep = timeStep;
        return ReduceCommands(options);
    }

    /// <summary>
    /// Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.
    /// </summary>
    /// <param name="options">`Optimize.reduceCommands`: resample and simplify an existing storyboard's commands with the generate sampling (per kind; loops and triggers kept).</param>
    /// <returns>The reduced storyboard and counts</returns>
    public static Model.OptimizeReduceCommandsResult ReduceCommands(OptimizeReduceCommandsOptions options) => Api.ReduceCommands(new Model.OptimizeReduceCommandsRequest(detectLoops: options.DetectLoops, easingBake: options.EasingBake, exportSettings: options.ExportSettings, sampling: options.Sampling, storyboard: options.Storyboard, text: options.Text, timeStep: options.TimeStep));

    /// <summary>
    /// Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
    /// </summary>
    /// <param name="keyframes">The keyframes (any number of value components).</param>
    /// <returns>The reduced keyframes</returns>
    public static Model.KeyframesResult ReduceKeyframes(List<Model.ChannelKeyframe> keyframes) =>
        ReduceKeyframes(new OptimizeReduceKeyframesOptions { Keyframes = keyframes });

    /// <summary>
    /// Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
    /// </summary>
    /// <param name="keyframes">The keyframes (any number of value components).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The reduced keyframes</returns>
    public static Model.KeyframesResult ReduceKeyframes(List<Model.ChannelKeyframe> keyframes, OptimizeReduceKeyframesOptions options)
    {
        options.Keyframes = keyframes;
        return ReduceKeyframes(options);
    }

    /// <summary>
    /// Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.
    /// </summary>
    /// <param name="options">`Optimize.reduceKeyframes`: simplify a keyframe list on its own.</param>
    /// <returns>The reduced keyframes</returns>
    public static Model.KeyframesResult ReduceKeyframes(OptimizeReduceKeyframesOptions options) => Api.ReduceKeyframes(new Model.OptimizeReduceKeyframesRequest(easingBake: options.EasingBake, keyframes: options.Keyframes, sampling: options.Sampling));

    /// <summary>
    /// Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
    /// </summary>
    /// <param name="keyframes">The keyframes (any number of value components).</param>
    /// <returns>The smoothed keyframes</returns>
    public static Model.KeyframesResult SmoothKeyframes(List<Model.ChannelKeyframe> keyframes) =>
        SmoothKeyframes(new OptimizeSmoothKeyframesOptions { Keyframes = keyframes });

    /// <summary>
    /// Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
    /// </summary>
    /// <param name="keyframes">The keyframes (any number of value components).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The smoothed keyframes</returns>
    public static Model.KeyframesResult SmoothKeyframes(List<Model.ChannelKeyframe> keyframes, OptimizeSmoothKeyframesOptions options)
    {
        options.Keyframes = keyframes;
        return SmoothKeyframes(options);
    }

    /// <summary>
    /// Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.
    /// </summary>
    /// <param name="options">`Optimize.smoothKeyframes`: remove jitter from a keyframe list without reducing it.</param>
    /// <returns>The smoothed keyframes</returns>
    public static Model.KeyframesResult SmoothKeyframes(OptimizeSmoothKeyframesOptions options) => Api.SmoothKeyframes(new Model.OptimizeSmoothKeyframesRequest(easingBake: options.EasingBake, keyframes: options.Keyframes, smoothing: options.Smoothing));
}
