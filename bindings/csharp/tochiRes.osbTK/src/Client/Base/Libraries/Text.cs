#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The stateless OsbClient `Text` base client.
/// </summary>
public class Text
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Text` API client bound to the stateless native bridge.</summary>
    protected static TextAPI Api =>
        new TextAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Lay out text against a bitmap glyph atlas and return positioned glyphs.
    /// </summary>
    /// <param name="Atlas">The glyph atlas.</param>
    /// <param name="Text">The text.</param>
    /// <returns>The laid-out glyphs</returns>
    public static Model.TextLayoutResult Layout(Model.GlyphAtlasInput Atlas, string Text) =>
        Layout(new TextLayoutOptions { Atlas = Atlas, Text = Text });

    /// <summary>
    /// Lay out text against a bitmap glyph atlas and return positioned glyphs.
    /// </summary>
    /// <param name="Atlas">The glyph atlas.</param>
    /// <param name="Text">The text.</param>
    /// <param name="LayoutOptions">The layout options.</param>
    /// <returns>The laid-out glyphs</returns>
    public static Model.TextLayoutResult Layout(Model.GlyphAtlasInput Atlas, string Text, Model.TextOptionsInput LayoutOptions) =>
        Layout(new TextLayoutOptions { Atlas = Atlas, Text = Text, LayoutOptions = LayoutOptions });

    /// <summary>
    /// Lay out text against a bitmap glyph atlas and return positioned glyphs.
    /// </summary>
    /// <param name="options">A text layout/plane request.</param>
    /// <returns>The laid-out glyphs</returns>
    public static Model.TextLayoutResult Layout(TextLayoutOptions options) => Api.Layout(new Model.TextLayoutRequest(options.Atlas, options.LayoutOptions, options.Text));

    /// <summary>
    /// Create a 3D text node ready to add to a scene from laid-out glyphs.
    /// </summary>
    /// <param name="Atlas">The glyph atlas.</param>
    /// <param name="Text">The text.</param>
    /// <returns>A text node ready for a scene</returns>
    public static Model.Node3dInput Plane(Model.GlyphAtlasInput Atlas, string Text) =>
        Plane(new TextLayoutOptions { Atlas = Atlas, Text = Text });

    /// <summary>
    /// Create a 3D text node ready to add to a scene from laid-out glyphs.
    /// </summary>
    /// <param name="Atlas">The glyph atlas.</param>
    /// <param name="Text">The text.</param>
    /// <param name="LayoutOptions">The layout options.</param>
    /// <returns>A text node ready for a scene</returns>
    public static Model.Node3dInput Plane(Model.GlyphAtlasInput Atlas, string Text, Model.TextOptionsInput LayoutOptions) =>
        Plane(new TextLayoutOptions { Atlas = Atlas, Text = Text, LayoutOptions = LayoutOptions });

    /// <summary>
    /// Create a 3D text node ready to add to a scene from laid-out glyphs.
    /// </summary>
    /// <param name="options">A text layout/plane request.</param>
    /// <returns>A text node ready for a scene</returns>
    public static Model.Node3dInput Plane(TextLayoutOptions options) => Api.Plane(new Model.TextLayoutRequest(options.Atlas, options.LayoutOptions, options.Text));
}
