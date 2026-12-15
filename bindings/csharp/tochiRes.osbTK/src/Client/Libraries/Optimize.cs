#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Optimize` client.
/// </summary>
public sealed class Optimize
{
    private readonly OptimizeAPI api;

    /// <summary>
    /// Creates a new `Optimize` client.
    /// </summary>
    public Optimize(OptimizeAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Optimize` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Optimize;

    /// <summary>
    /// Re-export .osb storyboard text using the requested writer settings.
    /// </summary>
    /// <param name="Text">The `.osb` storyboard text to re-export.</param>
    /// <returns>The exported `.osb` text</returns>
    public string ExportOsb(string Text) =>
        this.ExportOsb(new ExportOsbOptions { Text = Text });

    /// <summary>
    /// Re-export .osb storyboard text using the requested writer settings.
    /// </summary>
    /// <param name="Text">The `.osb` storyboard text to re-export.</param>
    /// <param name="ExportSettings">Optional writer/export settings.</param>
    /// <returns>The exported `.osb` text</returns>
    public string ExportOsb(string Text, Model.ExportSettingsInput ExportSettings) =>
        this.ExportOsb(new ExportOsbOptions { Text = Text, ExportSettings = ExportSettings });

    /// <summary>
    /// Re-export .osb storyboard text using the requested writer settings.
    /// </summary>
    /// <param name="options">A direct `.osb` export request from raw text.</param>
    /// <returns>The exported `.osb` text</returns>
    public string ExportOsb(ExportOsbOptions options) => api.ExportOsb(new Model.ExportOsbRequest(options.ExportSettings, options.Text)).Value;

    /// <summary>
    /// Export a storyboard model to .osb text using the requested writer settings.
    /// </summary>
    /// <param name="Storyboard">The storyboard model to export.</param>
    /// <returns>The exported `.osb` text</returns>
    public string ExportStoryboard(Model.Storyboard Storyboard) =>
        this.ExportStoryboard(new ExportStoryboardOptions { Storyboard = Storyboard });

    /// <summary>
    /// Export a storyboard model to .osb text using the requested writer settings.
    /// </summary>
    /// <param name="Storyboard">The storyboard model to export.</param>
    /// <param name="ExportSettings">Optional writer/export settings.</param>
    /// <returns>The exported `.osb` text</returns>
    public string ExportStoryboard(Model.Storyboard Storyboard, Model.ExportSettingsInput ExportSettings) =>
        this.ExportStoryboard(new ExportStoryboardOptions { Storyboard = Storyboard, ExportSettings = ExportSettings });

    /// <summary>
    /// Export a storyboard model to .osb text using the requested writer settings.
    /// </summary>
    /// <param name="options">A direct `.osb` export request from a storyboard model.</param>
    /// <returns>The exported `.osb` text</returns>
    public string ExportStoryboard(ExportStoryboardOptions options) => api.ExportStoryboard(new Model.ExportStoryboardRequest(options.ExportSettings, options.Storyboard)).Value;

    /// <summary>
    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    /// </summary>
    /// <param name="Options">The optimization options.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public Model.OptimizeResult OptimizeOsb(Model.OptimizeOptionsInput Options, string Text) =>
        this.OptimizeOsb(new OptimizeOptions { Options = Options, Text = Text });

    /// <summary>
    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    /// </summary>
    /// <param name="Options">The optimization options.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="ExportSettings">Optional writer/export settings for the optimized `.osb` text.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public Model.OptimizeResult OptimizeOsb(Model.OptimizeOptionsInput Options, string Text, Model.ExportSettingsInput ExportSettings) =>
        this.OptimizeOsb(new OptimizeOptions { Options = Options, Text = Text, ExportSettings = ExportSettings });

    /// <summary>
    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    /// </summary>
    /// <param name="options">An `.osb` optimization request.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public Model.OptimizeResult OptimizeOsb(OptimizeOptions options) => api.OptimizeOsb(new Model.OptimizeRequest(options.ExportSettings, options.Options, options.Text));

    /// <summary>
    /// Remove duplicate or unnecessary timing points from .osu text and return statistics.
    /// </summary>
    /// <param name="Text">The `.osu` beatmap text.</param>
    /// <returns>The optimized `.osu` text and stats</returns>
    public Model.OptimizeOsuResult OptimizeOsu(string Text) =>
        this.OptimizeOsu(new OptimizeOsuOptions { Text = Text });

    /// <summary>
    /// Remove duplicate or unnecessary timing points from .osu text and return statistics.
    /// </summary>
    /// <param name="options">An `.osu` optimization request.</param>
    /// <returns>The optimized `.osu` text and stats</returns>
    public Model.OptimizeOsuResult OptimizeOsu(OptimizeOsuOptions options) => api.OptimizeOsu(new Model.OptimizeOsuRequest(options.Text));

    /// <summary>
    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    /// </summary>
    /// <param name="Options">The optimization options.</param>
    /// <param name="Storyboard">The storyboard model (`Generator.storyboard` shape).</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public Model.OptimizeResult OptimizeStoryboard(Model.OptimizeOptionsInput Options, Model.Storyboard Storyboard) =>
        this.OptimizeStoryboard(new OptimizeStoryboardOptions { Options = Options, Storyboard = Storyboard });

    /// <summary>
    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    /// </summary>
    /// <param name="Options">The optimization options.</param>
    /// <param name="Storyboard">The storyboard model (`Generator.storyboard` shape).</param>
    /// <param name="ExportSettings">Optional writer/export settings for the optimized `.osb` text.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public Model.OptimizeResult OptimizeStoryboard(Model.OptimizeOptionsInput Options, Model.Storyboard Storyboard, Model.ExportSettingsInput ExportSettings) =>
        this.OptimizeStoryboard(new OptimizeStoryboardOptions { Options = Options, Storyboard = Storyboard, ExportSettings = ExportSettings });

    /// <summary>
    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    /// </summary>
    /// <param name="options">A live-model optimization/export request.</param>
    /// <returns>The optimized `.osb` text and stats</returns>
    public Model.OptimizeResult OptimizeStoryboard(OptimizeStoryboardOptions options) => api.OptimizeStoryboard(new Model.OptimizeStoryboardRequest(options.ExportSettings, options.Options, options.Storyboard));
}
