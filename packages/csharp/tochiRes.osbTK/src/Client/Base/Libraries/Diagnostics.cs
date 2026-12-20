#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Diagnostics` base client.
/// </summary>
public abstract class Diagnostics
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Diagnostics` API client bound to the stateless native bridge.</summary>
    protected static DiagnosticsAPI Api =>
        new DiagnosticsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Diagnose a beatmap model for timing, structure and metadata issues.
    /// </summary>
    /// <param name="beatmap">The beatmap model.</param>
    /// <returns>Diagnostics for the beatmap model</returns>
    public static Model.DiagnosticReport DiagnoseBeatmap(Model.Beatmap beatmap) =>
        DiagnoseBeatmap(new DiagnoseBeatmapOptions { Beatmap = beatmap });

    /// <summary>
    /// Diagnose a beatmap model for timing, structure and metadata issues.
    /// </summary>
    /// <param name="options">A diagnostics request for the beatmap model.</param>
    /// <returns>Diagnostics for the beatmap model</returns>
    public static Model.DiagnosticReport DiagnoseBeatmap(DiagnoseBeatmapOptions options) => Api.DiagnoseBeatmap(new Model.DiagnoseBeatmapRequest(beatmap: options.Beatmap));

    /// <summary>
    /// Diagnose .osb storyboard text for parse and authoring issues.
    /// </summary>
    /// <param name="text">The text payload.</param>
    /// <returns>Diagnostics for an `.osb` storyboard</returns>
    public static Model.DiagnosticReport DiagnoseOsb(string text) =>
        DiagnoseOsb(new TextRequestOptions { Text = text });

    /// <summary>
    /// Diagnose .osb storyboard text for parse and authoring issues.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>Diagnostics for an `.osb` storyboard</returns>
    public static Model.DiagnosticReport DiagnoseOsb(TextRequestOptions options) => Api.DiagnoseOsb(new Model.TextRequest(text: options.Text));

    /// <summary>
    /// Diagnose .osu beatmap text for timing and structure issues.
    /// </summary>
    /// <param name="text">The text payload.</param>
    /// <returns>Diagnostics for an `.osu` beatmap</returns>
    public static Model.DiagnosticReport DiagnoseOsu(string text) =>
        DiagnoseOsu(new TextRequestOptions { Text = text });

    /// <summary>
    /// Diagnose .osu beatmap text for timing and structure issues.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>Diagnostics for an `.osu` beatmap</returns>
    public static Model.DiagnosticReport DiagnoseOsu(TextRequestOptions options) => Api.DiagnoseOsu(new Model.TextRequest(text: options.Text));

    /// <summary>
    /// Diagnose a storyboard model for command, timing and overlap issues.
    /// </summary>
    /// <param name="storyboard">The storyboard model.</param>
    /// <returns>Diagnostics for the storyboard model</returns>
    public static Model.DiagnosticReport DiagnoseStoryboard(Model.Storyboard storyboard) =>
        DiagnoseStoryboard(new DiagnoseStoryboardOptions { Storyboard = storyboard });

    /// <summary>
    /// Diagnose a storyboard model for command, timing and overlap issues.
    /// </summary>
    /// <param name="options">A diagnostics request for the storyboard model.</param>
    /// <returns>Diagnostics for the storyboard model</returns>
    public static Model.DiagnosticReport DiagnoseStoryboard(DiagnoseStoryboardOptions options) => Api.DiagnoseStoryboard(new Model.DiagnoseStoryboardRequest(storyboard: options.Storyboard));

    /// <summary>
    /// Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
    /// </summary>
    /// <param name="storyboard">The storyboard model.</param>
    /// <returns>The worst frames and the frame-load findings</returns>
    public static Model.FrameStatsResult FrameStats(Model.Storyboard storyboard) =>
        FrameStats(new FrameStatsRequestOptions { Storyboard = storyboard });

    /// <summary>
    /// Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
    /// </summary>
    /// <param name="storyboard">The storyboard model.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The worst frames and the frame-load findings</returns>
    public static Model.FrameStatsResult FrameStats(Model.Storyboard storyboard, FrameStatsRequestOptions options)
    {
        options.Storyboard = storyboard;
        return FrameStats(options);
    }

    /// <summary>
    /// Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.
    /// </summary>
    /// <param name="options">A frame-load analysis request for the storyboard model.</param>
    /// <returns>The worst frames and the frame-load findings</returns>
    public static Model.FrameStatsResult FrameStats(FrameStatsRequestOptions options) => Api.FrameStats(new Model.FrameStatsRequest(options: options.Options, storyboard: options.Storyboard));
}
