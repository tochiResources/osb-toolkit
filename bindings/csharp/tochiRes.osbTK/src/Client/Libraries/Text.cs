#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Libraries;

/// <summary>
/// The OsbClient `Text` client.
/// </summary>
public sealed class Text
{
    private readonly TextAPI api;

    /// <summary>
    /// Creates a new `Text` client.
    /// </summary>
    public Text(TextAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Text` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Text;

    /// <summary>
    /// Lay out text against a bitmap glyph atlas and return positioned glyphs.
    /// </summary>
    /// <param name="Atlas">The glyph atlas.</param>
    /// <param name="Text">The text.</param>
    /// <returns>The laid-out glyphs</returns>
    public Model.TextLayoutResult Layout(Model.GlyphAtlasInput Atlas, string Text) =>
        this.Layout(new TextLayoutOptions { Atlas = Atlas, Text = Text });

    /// <summary>
    /// Lay out text against a bitmap glyph atlas and return positioned glyphs.
    /// </summary>
    /// <param name="Atlas">The glyph atlas.</param>
    /// <param name="Text">The text.</param>
    /// <param name="LayoutOptions">The layout options.</param>
    /// <returns>The laid-out glyphs</returns>
    public Model.TextLayoutResult Layout(Model.GlyphAtlasInput Atlas, string Text, Model.TextOptionsInput LayoutOptions) =>
        this.Layout(new TextLayoutOptions { Atlas = Atlas, Text = Text, LayoutOptions = LayoutOptions });

    /// <summary>
    /// Lay out text against a bitmap glyph atlas and return positioned glyphs.
    /// </summary>
    /// <param name="options">A text layout/plane request.</param>
    /// <returns>The laid-out glyphs</returns>
    public Model.TextLayoutResult Layout(TextLayoutOptions options) => api.Layout(new Model.TextLayoutRequest(options.Atlas, options.LayoutOptions, options.Text));

    /// <summary>
    /// Create a 3D text node ready to add to a scene from laid-out glyphs.
    /// </summary>
    /// <param name="Atlas">The glyph atlas.</param>
    /// <param name="Text">The text.</param>
    /// <returns>A text node ready for a scene</returns>
    public Model.Node3dInput Plane(Model.GlyphAtlasInput Atlas, string Text) =>
        this.Plane(new TextLayoutOptions { Atlas = Atlas, Text = Text });

    /// <summary>
    /// Create a 3D text node ready to add to a scene from laid-out glyphs.
    /// </summary>
    /// <param name="Atlas">The glyph atlas.</param>
    /// <param name="Text">The text.</param>
    /// <param name="LayoutOptions">The layout options.</param>
    /// <returns>A text node ready for a scene</returns>
    public Model.Node3dInput Plane(Model.GlyphAtlasInput Atlas, string Text, Model.TextOptionsInput LayoutOptions) =>
        this.Plane(new TextLayoutOptions { Atlas = Atlas, Text = Text, LayoutOptions = LayoutOptions });

    /// <summary>
    /// Create a 3D text node ready to add to a scene from laid-out glyphs.
    /// </summary>
    /// <param name="options">A text layout/plane request.</param>
    /// <returns>A text node ready for a scene</returns>
    public Model.Node3dInput Plane(TextLayoutOptions options) => api.Plane(new Model.TextLayoutRequest(options.Atlas, options.LayoutOptions, options.Text));
}
