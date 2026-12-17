#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Parsing` base client.
/// </summary>
public abstract class Parsing
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Parsing` API client bound to the stateless native bridge.</summary>
    protected static ParsingAPI Api =>
        new ParsingAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Serialize a beatmap model back to .osu text.
    /// </summary>
    /// <param name="Beatmap">The beatmap to serialize.</param>
    /// <returns>The serialized .osu text</returns>
    public static Model.ExportOsuResult ExportOsu(Model.Beatmap Beatmap) =>
        ExportOsu(new ExportOsuOptions { Beatmap = Beatmap });

    /// <summary>
    /// Serialize a beatmap model back to .osu text.
    /// </summary>
    /// <param name="options">A request to export a beatmap as `.osu` text.</param>
    /// <returns>The serialized .osu text</returns>
    public static Model.ExportOsuResult ExportOsu(ExportOsuOptions options) => Api.ExportOsu(new Model.ExportOsuRequest(options.Beatmap));

    /// <summary>
    /// Pack the listed files into an .osz archive and return its manifest.
    /// </summary>
    /// <param name="Files">The files to pack (they are stored under their base names).</param>
    /// <param name="Output">The output `.osz` path.</param>
    /// <returns>The written archive manifest</returns>
    public static Model.OszManifest ExportOsz(List<string> Files, string Output) =>
        ExportOsz(new OszExportOptions { Files = Files, Output = Output });

    /// <summary>
    /// Pack the listed files into an .osz archive and return its manifest.
    /// </summary>
    /// <param name="options">An `.osz` export request.</param>
    /// <returns>The written archive manifest</returns>
    public static Model.OszManifest ExportOsz(OszExportOptions options) => Api.ExportOsz(new Model.OszExportRequest(options.Files, options.Output));

    /// <summary>
    /// Extract an .osz archive into a directory and return its manifest.
    /// </summary>
    /// <param name="OutputDir">The directory to extract into.</param>
    /// <param name="Path">The `.osz` path.</param>
    /// <returns>The extracted archive manifest</returns>
    public static Model.OszManifest ImportOsz(string OutputDir, string Path) =>
        ImportOsz(new OszImportOptions { OutputDir = OutputDir, Path = Path });

    /// <summary>
    /// Extract an .osz archive into a directory and return its manifest.
    /// </summary>
    /// <param name="options">An `.osz` import request.</param>
    /// <returns>The extracted archive manifest</returns>
    public static Model.OszManifest ImportOsz(OszImportOptions options) => Api.ImportOsz(new Model.OszImportRequest(options.OutputDir, options.Path));

    /// <summary>
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseGltf(List<int> Bytes) =>
        ParseGltf(new ParseBytesOptions { Bytes = Bytes });

    /// <summary>
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseGltf(List<int> Bytes, Model.ObjParseOptions ParseOptions) =>
        ParseGltf(new ParseBytesOptions { Bytes = Bytes, ParseOptions = ParseOptions });

    /// <summary>
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="options">A binary STL/GLB parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseGltf(ParseBytesOptions options) => Api.ParseGltf(new Model.ParseBytesRequest(options.Bytes, options.ParseOptions));

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="Text">The OBJ text.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseObj(string Text) =>
        ParseObj(new ParseObjOptions { Text = Text });

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="Text">The OBJ text.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseObj(string Text, Model.ObjParseOptions ParseOptions) =>
        ParseObj(new ParseObjOptions { Text = Text, ParseOptions = ParseOptions });

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="options">A text-based OBJ parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseObj(ParseObjOptions options) => Api.ParseObj(new Model.ParseObjRequest(options.ParseOptions, options.Text));

    /// <summary>
    /// Parse .osb storyboard text into a sprite-count summary.
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>The storyboard summary</returns>
    public static Model.ParseOsbResult ParseOsb(string Text) =>
        ParseOsb(new TextRequestOptions { Text = Text });

    /// <summary>
    /// Parse .osb storyboard text into a sprite-count summary.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>The storyboard summary</returns>
    public static Model.ParseOsbResult ParseOsb(TextRequestOptions options) => Api.ParseOsb(new Model.TextRequest(options.Text));

    /// <summary>
    /// Parse .osu beatmap text into the typed beatmap model.
    /// </summary>
    /// <param name="Text">The text payload.</param>
    /// <returns>The parsed beatmap</returns>
    public static Model.Beatmap ParseOsu(string Text) =>
        ParseOsu(new TextRequestOptions { Text = Text });

    /// <summary>
    /// Parse .osu beatmap text into the typed beatmap model.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>The parsed beatmap</returns>
    public static Model.Beatmap ParseOsu(TextRequestOptions options) => Api.ParseOsu(new Model.TextRequest(options.Text));

    /// <summary>
    /// Parse a .osu beatmap file into the typed beatmap model.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The parsed beatmap</returns>
    public static Model.Beatmap ParseOsuFile(string Path) =>
        ParseOsuFile(new PathOptions { Path = Path });

    /// <summary>
    /// Parse a .osu beatmap file into the typed beatmap model.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The parsed beatmap</returns>
    public static Model.Beatmap ParseOsuFile(PathOptions options) => Api.ParseOsuFile(new Model.PathRequest(options.Path));

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseStl(List<int> Bytes) =>
        ParseStl(new ParseBytesOptions { Bytes = Bytes });

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="Bytes">The file bytes.</param>
    /// <param name="ParseOptions">Parsing/material options.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseStl(List<int> Bytes, Model.ObjParseOptions ParseOptions) =>
        ParseStl(new ParseBytesOptions { Bytes = Bytes, ParseOptions = ParseOptions });

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="options">A binary STL/GLB parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseStl(ParseBytesOptions options) => Api.ParseStl(new Model.ParseBytesRequest(options.Bytes, options.ParseOptions));

    /// <summary>
    /// Simplify a polyline with Douglas-Peucker tolerance.
    /// </summary>
    /// <param name="Points">The polyline to simplify.</param>
    /// <param name="Tolerance">The maximum deviation to allow.</param>
    /// <returns>The simplified polyline</returns>
    public static Model.PointListResult Simplify(List<Model.Vector2> Points, double Tolerance) =>
        Simplify(new SimplifyOptions { Points = Points, Tolerance = Tolerance });

    /// <summary>
    /// Simplify a polyline with Douglas-Peucker tolerance.
    /// </summary>
    /// <param name="options">A Douglas-Peucker simplification request.</param>
    /// <returns>The simplified polyline</returns>
    public static Model.PointListResult Simplify(SimplifyOptions options) => Api.Simplify(new Model.SimplifyRequest(options.Points, options.Tolerance));
}
