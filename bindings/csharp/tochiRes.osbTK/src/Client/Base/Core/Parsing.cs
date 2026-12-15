#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract OsbClient `Parsing` base client.
/// </summary>
public abstract class Parsing : IDisposable
{
    private readonly ParsingAPI api;

    /// <summary>
    /// Creates a new abstract `Parsing` base client.
    /// </summary>
    protected Parsing(ParsingAPI api)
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
    /// Serialize a beatmap model back to .osu text.
    /// </summary>
    /// <param name="Beatmap">The beatmap to serialize.</param>
    /// <returns>The serialized .osu text</returns>
    public Model.ExportOsuResult ExportOsu(Model.Beatmap Beatmap) =>
        this.ExportOsu(new ExportOsuOptions { Beatmap = Beatmap });

    /// <summary>
    /// Serialize a beatmap model back to .osu text.
    /// </summary>
    /// <param name="options">A request to export a beatmap as `.osu` text.</param>
    /// <returns>The serialized .osu text</returns>
    public Model.ExportOsuResult ExportOsu(ExportOsuOptions options) => api.ExportOsu(new Model.ExportOsuRequest(options.Beatmap));

    /// <summary>
    /// Pack the listed files into an .osz archive and return its manifest.
    /// </summary>
    /// <param name="Files">The files to pack (they are stored under their base names).</param>
    /// <param name="Output">The output `.osz` path.</param>
    /// <returns>The written archive manifest</returns>
    public Model.OszManifest ExportOsz(List<string> Files, string Output) =>
        this.ExportOsz(new OszExportOptions { Files = Files, Output = Output });

    /// <summary>
    /// Pack the listed files into an .osz archive and return its manifest.
    /// </summary>
    /// <param name="options">An `.osz` export request.</param>
    /// <returns>The written archive manifest</returns>
    public Model.OszManifest ExportOsz(OszExportOptions options) => api.ExportOsz(new Model.OszExportRequest(options.Files, options.Output));

    /// <summary>
    /// Extract an .osz archive into a directory and return its manifest.
    /// </summary>
    /// <param name="OutputDir">The directory to extract into.</param>
    /// <param name="Path">The `.osz` path.</param>
    /// <returns>The extracted archive manifest</returns>
    public Model.OszManifest ImportOsz(string OutputDir, string Path) =>
        this.ImportOsz(new OszImportOptions { OutputDir = OutputDir, Path = Path });

    /// <summary>
    /// Extract an .osz archive into a directory and return its manifest.
    /// </summary>
    /// <param name="options">An `.osz` import request.</param>
    /// <returns>The extracted archive manifest</returns>
    public Model.OszManifest ImportOsz(OszImportOptions options) => api.ImportOsz(new Model.OszImportRequest(options.OutputDir, options.Path));

    /// <summary>
    /// Parse .osb storyboard text into a sprite-count summary.
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>The storyboard summary</returns>
    public Model.ParseOsbResult ParseOsb(string Text) =>
        this.ParseOsb(new TextOptions { Text = Text });

    /// <summary>
    /// Parse .osb storyboard text into a sprite-count summary.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>The storyboard summary</returns>
    public Model.ParseOsbResult ParseOsb(TextOptions options) => api.ParseOsb(new Model.TextRequest(options.Text));

    /// <summary>
    /// Parse .osu beatmap text into the typed beatmap model.
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>The parsed beatmap</returns>
    public Model.Beatmap ParseOsu(string Text) =>
        this.ParseOsu(new TextOptions { Text = Text });

    /// <summary>
    /// Parse .osu beatmap text into the typed beatmap model.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>The parsed beatmap</returns>
    public Model.Beatmap ParseOsu(TextOptions options) => api.ParseOsu(new Model.TextRequest(options.Text));

    /// <summary>
    /// Parse a .osu beatmap file into the typed beatmap model.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The parsed beatmap</returns>
    public Model.Beatmap ParseOsuFile(string Path) =>
        this.ParseOsuFile(new PathOptions { Path = Path });

    /// <summary>
    /// Parse a .osu beatmap file into the typed beatmap model.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The parsed beatmap</returns>
    public Model.Beatmap ParseOsuFile(PathOptions options) => api.ParseOsuFile(new Model.PathRequest(options.Path));

    /// <summary>
    /// Simplify a polyline with Douglas-Peucker tolerance.
    /// </summary>
    /// <param name="Points">The polyline to simplify.</param>
    /// <param name="Tolerance">The maximum deviation to allow.</param>
    /// <returns>The simplified polyline</returns>
    public Model.PointListResult Simplify(List<Model.Vector2> Points, double Tolerance) =>
        this.Simplify(new SimplifyOptions { Points = Points, Tolerance = Tolerance });

    /// <summary>
    /// Simplify a polyline with Douglas-Peucker tolerance.
    /// </summary>
    /// <param name="options">A Douglas-Peucker simplification request.</param>
    /// <returns>The simplified polyline</returns>
    public Model.PointListResult Simplify(SimplifyOptions options) => api.Simplify(new Model.SimplifyRequest(options.Points, options.Tolerance));
}
