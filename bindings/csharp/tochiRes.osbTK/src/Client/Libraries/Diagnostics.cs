#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The clean `Diagnostics` client.
/// </summary>
public sealed class Diagnostics
{
    private readonly DiagnosticsAPI api;

    public Diagnostics(DiagnosticsAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Diagnostics;

    /// <summary>
    /// A diagnostics request for the beatmap model.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>Diagnostics for the beatmap model</returns>
    public Model.DiagnosticReport DiagnoseBeatmap(Model.Beatmap Beatmap) =>
        this.DiagnoseBeatmap(new DiagnoseBeatmapOptions { Beatmap = Beatmap });

    /// <summary>
    /// A diagnostics request for the beatmap model.
    /// </summary>
    /// <param name="options">A diagnostics request for the beatmap model.</param>
    /// <returns>Diagnostics for the beatmap model</returns>
    public Model.DiagnosticReport DiagnoseBeatmap(DiagnoseBeatmapOptions options) => api.DiagnoseBeatmap(new Model.DiagnoseBeatmapRequest(options.Beatmap));

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>Diagnostics for an `.osb` storyboard</returns>
    public Model.DiagnosticReport DiagnoseOsb(string Text) =>
        this.DiagnoseOsb(new TextOptions { Text = Text });

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>Diagnostics for an `.osb` storyboard</returns>
    public Model.DiagnosticReport DiagnoseOsb(TextOptions options) => api.DiagnoseOsb(new Model.TextRequest(options.Text));

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>Diagnostics for an `.osu` beatmap</returns>
    public Model.DiagnosticReport DiagnoseOsu(string Text) =>
        this.DiagnoseOsu(new TextOptions { Text = Text });

    /// <summary>
    /// A request carrying a block of text (an effect script, `.osu` or `.osb`).
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>Diagnostics for an `.osu` beatmap</returns>
    public Model.DiagnosticReport DiagnoseOsu(TextOptions options) => api.DiagnoseOsu(new Model.TextRequest(options.Text));

    /// <summary>
    /// A diagnostics request for the storyboard model.
    /// </summary>
    /// <param name="Storyboard">The storyboard model.</param>
    /// <returns>Diagnostics for the storyboard model</returns>
    public Model.DiagnosticReport DiagnoseStoryboard(Model.Storyboard Storyboard) =>
        this.DiagnoseStoryboard(new DiagnoseStoryboardOptions { Storyboard = Storyboard });

    /// <summary>
    /// A diagnostics request for the storyboard model.
    /// </summary>
    /// <param name="options">A diagnostics request for the storyboard model.</param>
    /// <returns>Diagnostics for the storyboard model</returns>
    public Model.DiagnosticReport DiagnoseStoryboard(DiagnoseStoryboardOptions options) => api.DiagnoseStoryboard(new Model.DiagnoseStoryboardRequest(options.Storyboard));
}
