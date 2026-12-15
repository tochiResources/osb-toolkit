#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract OsbClient `Diagnostics` base client.
/// </summary>
public abstract class Diagnostics : IDisposable
{
    private readonly DiagnosticsAPI api;

    /// <summary>
    /// Creates a new abstract `Diagnostics` base client.
    /// </summary>
    protected Diagnostics(DiagnosticsAPI api)
    {
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; private set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }

    /// <summary>
    /// Diagnose a beatmap model for timing, structure and metadata issues.
    /// </summary>
    /// <param name="Beatmap">The beatmap model.</param>
    /// <returns>Diagnostics for the beatmap model</returns>
    public Model.DiagnosticReport DiagnoseBeatmap(Model.Beatmap Beatmap) =>
        this.DiagnoseBeatmap(new DiagnoseBeatmapOptions { Beatmap = Beatmap });

    /// <summary>
    /// Diagnose a beatmap model for timing, structure and metadata issues.
    /// </summary>
    /// <param name="options">A diagnostics request for the beatmap model.</param>
    /// <returns>Diagnostics for the beatmap model</returns>
    public Model.DiagnosticReport DiagnoseBeatmap(DiagnoseBeatmapOptions options) => api.DiagnoseBeatmap(new Model.DiagnoseBeatmapRequest(options.Beatmap));

    /// <summary>
    /// Diagnose .osb storyboard text for parse and authoring issues.
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>Diagnostics for an `.osb` storyboard</returns>
    public Model.DiagnosticReport DiagnoseOsb(string Text) =>
        this.DiagnoseOsb(new TextOptions { Text = Text });

    /// <summary>
    /// Diagnose .osb storyboard text for parse and authoring issues.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>Diagnostics for an `.osb` storyboard</returns>
    public Model.DiagnosticReport DiagnoseOsb(TextOptions options) => api.DiagnoseOsb(new Model.TextRequest(options.Text));

    /// <summary>
    /// Diagnose .osu beatmap text for timing and structure issues.
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>Diagnostics for an `.osu` beatmap</returns>
    public Model.DiagnosticReport DiagnoseOsu(string Text) =>
        this.DiagnoseOsu(new TextOptions { Text = Text });

    /// <summary>
    /// Diagnose .osu beatmap text for timing and structure issues.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>Diagnostics for an `.osu` beatmap</returns>
    public Model.DiagnosticReport DiagnoseOsu(TextOptions options) => api.DiagnoseOsu(new Model.TextRequest(options.Text));

    /// <summary>
    /// Diagnose a storyboard model for command, timing and overlap issues.
    /// </summary>
    /// <param name="Storyboard">The storyboard model.</param>
    /// <returns>Diagnostics for the storyboard model</returns>
    public Model.DiagnosticReport DiagnoseStoryboard(Model.Storyboard Storyboard) =>
        this.DiagnoseStoryboard(new DiagnoseStoryboardOptions { Storyboard = Storyboard });

    /// <summary>
    /// Diagnose a storyboard model for command, timing and overlap issues.
    /// </summary>
    /// <param name="options">A diagnostics request for the storyboard model.</param>
    /// <returns>Diagnostics for the storyboard model</returns>
    public Model.DiagnosticReport DiagnoseStoryboard(DiagnoseStoryboardOptions options) => api.DiagnoseStoryboard(new Model.DiagnoseStoryboardRequest(options.Storyboard));
}
