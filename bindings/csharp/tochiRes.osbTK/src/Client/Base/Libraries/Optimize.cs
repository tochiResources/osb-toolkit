#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The stateless OsbClient `Optimize` base client.
/// </summary>
public class Optimize
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Optimize` API client bound to the stateless native bridge.</summary>
    protected static OptimizeAPI Api =>
        new OptimizeAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Re-export .osb storyboard text using the requested writer settings.
    /// </summary>
    /// <param name="Text">The `.osb` storyboard text to re-export.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportOsb(string Text) =>
        ExportOsb(new ExportOsbOptions { Text = Text });

    /// <summary>
    /// Re-export .osb storyboard text using the requested writer settings.
    /// </summary>
    /// <param name="Text">The `.osb` storyboard text to re-export.</param>
    /// <param name="ExportSettings">Optional writer/export settings.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportOsb(string Text, Model.ExportSettingsInput ExportSettings) =>
        ExportOsb(new ExportOsbOptions { Text = Text, ExportSettings = ExportSettings });

    /// <summary>
    /// Re-export .osb storyboard text using the requested writer settings.
    /// </summary>
    /// <param name="options">A direct `.osb` export request from raw text.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportOsb(ExportOsbOptions options) => Api.ExportOsb(new Model.ExportOsbRequest(options.ExportSettings, options.Text)).Value;

    /// <summary>
    /// Export a storyboard model to .osb text using the requested writer settings.
    /// </summary>
    /// <param name="Storyboard">The storyboard model to export.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportStoryboard(Model.Storyboard Storyboard) =>
        ExportStoryboard(new ExportStoryboardOptions { Storyboard = Storyboard });

    /// <summary>
    /// Export a storyboard model to .osb text using the requested writer settings.
    /// </summary>
    /// <param name="Storyboard">The storyboard model to export.</param>
    /// <param name="ExportSettings">Optional writer/export settings.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportStoryboard(Model.Storyboard Storyboard, Model.ExportSettingsInput ExportSettings) =>
        ExportStoryboard(new ExportStoryboardOptions { Storyboard = Storyboard, ExportSettings = ExportSettings });

    /// <summary>
    /// Export a storyboard model to .osb text using the requested writer settings.
    /// </summary>
    /// <param name="options">A direct `.osb` export request from a storyboard model.</param>
    /// <returns>The exported `.osb` text</returns>
    public static string ExportStoryboard(ExportStoryboardOptions options) => Api.ExportStoryboard(new Model.ExportStoryboardRequest(options.ExportSettings, options.Storyboard)).Value;

    /// <summary>
    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    /// </summary>
    /// <param name="Options">The optimization options.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeOsb(Model.OptimizeOptionsInput Options, string Text) =>
        OptimizeOsb(new OptimizeOptions { Options = Options, Text = Text });

    /// <summary>
    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    /// </summary>
    /// <param name="Options">The optimization options.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="ExportSettings">Optional writer/export settings for the optimized `.osb` text.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeOsb(Model.OptimizeOptionsInput Options, string Text, Model.ExportSettingsInput ExportSettings) =>
        OptimizeOsb(new OptimizeOptions { Options = Options, Text = Text, ExportSettings = ExportSettings });

    /// <summary>
    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    /// </summary>
    /// <param name="options">An `.osb` optimization request.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeOsb(OptimizeOptions options) => Api.OptimizeOsb(new Model.OptimizeRequest(options.ExportSettings, options.Options, options.Text));

    /// <summary>
    /// Remove duplicate or unnecessary timing points from .osu text and return statistics.
    /// </summary>
    /// <param name="Text">The `.osu` beatmap text.</param>
    /// <returns>The optimized `.osu` text and stats</returns>
    public static Model.OptimizeOsuResult OptimizeOsu(string Text) =>
        OptimizeOsu(new OptimizeOsuOptions { Text = Text });

    /// <summary>
    /// Remove duplicate or unnecessary timing points from .osu text and return statistics.
    /// </summary>
    /// <param name="options">An `.osu` optimization request.</param>
    /// <returns>The optimized `.osu` text and stats</returns>
    public static Model.OptimizeOsuResult OptimizeOsu(OptimizeOsuOptions options) => Api.OptimizeOsu(new Model.OptimizeOsuRequest(options.Text));

    /// <summary>
    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    /// </summary>
    /// <param name="Options">The optimization options.</param>
    /// <param name="Storyboard">The storyboard model (`Generator.storyboard` shape).</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeStoryboard(Model.OptimizeOptionsInput Options, Model.Storyboard Storyboard) =>
        OptimizeStoryboard(new OptimizeStoryboardOptions { Options = Options, Storyboard = Storyboard });

    /// <summary>
    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    /// </summary>
    /// <param name="Options">The optimization options.</param>
    /// <param name="Storyboard">The storyboard model (`Generator.storyboard` shape).</param>
    /// <param name="ExportSettings">Optional writer/export settings for the optimized `.osb` text.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeStoryboard(Model.OptimizeOptionsInput Options, Model.Storyboard Storyboard, Model.ExportSettingsInput ExportSettings) =>
        OptimizeStoryboard(new OptimizeStoryboardOptions { Options = Options, Storyboard = Storyboard, ExportSettings = ExportSettings });

    /// <summary>
    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    /// </summary>
    /// <param name="options">A live-model optimization/export request.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public static Model.OptimizeResult OptimizeStoryboard(OptimizeStoryboardOptions options) => Api.OptimizeStoryboard(new Model.OptimizeStoryboardRequest(options.ExportSettings, options.Options, options.Storyboard));
}
