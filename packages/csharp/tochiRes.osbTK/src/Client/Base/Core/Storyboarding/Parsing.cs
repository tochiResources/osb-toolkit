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
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="bytes">The file bytes.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseGltf(List<int> bytes) =>
        ParseGltf(new ParseBytesOptions { Bytes = bytes });

    /// <summary>
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="bytes">The file bytes.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseGltf(List<int> bytes, ParseBytesOptions options)
    {
        options.Bytes = bytes;
        return ParseGltf(options);
    }

    /// <summary>
    /// Parse a glTF binary or text mesh into a 3D mesh node.
    /// </summary>
    /// <param name="options">A binary STL/GLB parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseGltf(ParseBytesOptions options) => Api.ParseGltf(new Model.ParseBytesRequest(bytes: options.Bytes, parseOptions: options.ParseOptions));

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="text">The OBJ text.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseObj(string text) =>
        ParseObj(new ParseObjOptions { Text = text });

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="text">The OBJ text.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseObj(string text, ParseObjOptions options)
    {
        options.Text = text;
        return ParseObj(options);
    }

    /// <summary>
    /// Parse Wavefront OBJ text into a 3D mesh node.
    /// </summary>
    /// <param name="options">A text-based OBJ parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseObj(ParseObjOptions options) => Api.ParseObj(new Model.ParseObjRequest(parseOptions: options.ParseOptions, text: options.Text));

    /// <summary>
    /// Parse .osb storyboard text into a sprite-count summary.
    /// </summary>
    /// <param name="text">The text payload.</param>
    /// <returns>The storyboard summary</returns>
    public static Model.ParseOsbResult ParseOsb(string text) =>
        ParseOsb(new TextRequestOptions { Text = text });

    /// <summary>
    /// Parse .osb storyboard text into a sprite-count summary.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>The storyboard summary</returns>
    public static Model.ParseOsbResult ParseOsb(TextRequestOptions options) => Api.ParseOsb(new Model.TextRequest(text: options.Text));

    /// <summary>
    /// Parse .osu beatmap text into the typed beatmap model.
    /// </summary>
    /// <param name="text">The text payload.</param>
    /// <returns>The parsed beatmap</returns>
    public static Model.Beatmap ParseOsu(string text) =>
        ParseOsu(new TextRequestOptions { Text = text });

    /// <summary>
    /// Parse .osu beatmap text into the typed beatmap model.
    /// </summary>
    /// <param name="options">A request carrying a block of text (an effect script, `.osu` or `.osb`).</param>
    /// <returns>The parsed beatmap</returns>
    public static Model.Beatmap ParseOsu(TextRequestOptions options) => Api.ParseOsu(new Model.TextRequest(text: options.Text));

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="bytes">The file bytes.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseStl(List<int> bytes) =>
        ParseStl(new ParseBytesOptions { Bytes = bytes });

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="bytes">The file bytes.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseStl(List<int> bytes, ParseBytesOptions options)
    {
        options.Bytes = bytes;
        return ParseStl(options);
    }

    /// <summary>
    /// Parse binary or text STL mesh data into a 3D mesh node.
    /// </summary>
    /// <param name="options">A binary STL/GLB parsing request.</param>
    /// <returns>The parsed mesh node</returns>
    public static Model.Node3d ParseStl(ParseBytesOptions options) => Api.ParseStl(new Model.ParseBytesRequest(bytes: options.Bytes, parseOptions: options.ParseOptions));

    /// <summary>
    /// Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
    /// </summary>
    /// <param name="text">The `.osb` or `.osu [Events]` text payload.</param>
    /// <returns>The parsed storyboard</returns>
    public static Model.Storyboard ParseStoryboard(string text) =>
        ParseStoryboard(new ParseStoryboardOptions { Text = text });

    /// <summary>
    /// Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
    /// </summary>
    /// <param name="text">The `.osb` or `.osu [Events]` text payload.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The parsed storyboard</returns>
    public static Model.Storyboard ParseStoryboard(string text, ParseStoryboardOptions options)
    {
        options.Text = text;
        return ParseStoryboard(options);
    }

    /// <summary>
    /// Parse .osb (or .osu [Events]) storyboard text into the storyboard model: layers, sprites, animations, samples, commands, loops and triggers.
    /// </summary>
    /// <param name="options">A request parsing storyboard text into the storyboard model.</param>
    /// <returns>The parsed storyboard</returns>
    public static Model.Storyboard ParseStoryboard(ParseStoryboardOptions options) => Api.ParseStoryboard(new Model.ParseStoryboardRequest(detectLoops: options.DetectLoops, text: options.Text));
}
