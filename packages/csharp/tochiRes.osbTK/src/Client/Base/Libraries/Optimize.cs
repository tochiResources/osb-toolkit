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
}
