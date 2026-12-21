#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Text` base client.
/// </summary>
public abstract class Text
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Text` API client bound to the stateless native bridge.</summary>
    protected static TextAPI Api =>
        new TextAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
    /// </summary>
    /// <returns>The text style</returns>
    public static Model.TextStyle CreateStyle() =>
        CreateStyle(new TextStyleCreateOptions {  });

    /// <summary>
    /// Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
    /// </summary>
    /// <param name="size">The font size in pixels (the em height).</param>
    /// <returns>The text style</returns>
    public static Model.TextStyle CreateStyle(double size) =>
        CreateStyle(new TextStyleCreateOptions { Size = size });

    /// <summary>
    /// Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
    /// </summary>
    /// <param name="size">The font size in pixels (the em height).</param>
    /// <param name="color">The fill color.</param>
    /// <returns>The text style</returns>
    public static Model.TextStyle CreateStyle(double size, Model.Color4 color) =>
        CreateStyle(new TextStyleCreateOptions { Size = size, Color = color });

    /// <summary>
    /// Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
    /// </summary>
    /// <param name="size">The font size in pixels (the em height).</param>
    /// <param name="color">The fill color.</param>
    /// <param name="font">The font.</param>
    /// <returns>The text style</returns>
    public static Model.TextStyle CreateStyle(double size, Model.Color4 color, Model.TextFont font) =>
        CreateStyle(new TextStyleCreateOptions { Size = size, Color = color, Font = font });

    /// <summary>
    /// Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
    /// </summary>
    /// <param name="size">The font size in pixels (the em height).</param>
    /// <param name="color">The fill color.</param>
    /// <param name="font">The font.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The text style</returns>
    public static Model.TextStyle CreateStyle(double size, Model.Color4 color, Model.TextFont font, TextStyleCreateOptions options)
    {
        options.Size = size;
        options.Color = color;
        options.Font = font;
        return CreateStyle(options);
    }

    /// <summary>
    /// Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
    /// </summary>
    /// <param name="options">A request to create a text style with defaults filled in.</param>
    /// <returns>The text style</returns>
    public static Model.TextStyle CreateStyle(TextStyleCreateOptions options) => Api.CreateStyle(new Model.TextStyleCreateRequest(align: options.Align, boxHeight: options.BoxHeight, boxWidth: options.BoxWidth, color: options.Color, direction: options.Direction, effects: options.Effects, font: options.Font, justify: options.Justify, kerning: options.Kerning, letterSpacing: options.LetterSpacing, lineHeight: options.LineHeight, maxWidth: options.MaxWidth, padding: options.Padding, runs: options.Runs, size: options.Size, wordSpacing: options.WordSpacing));

    /// <summary>
    /// Lay out text against a bitmap glyph atlas and return positioned glyphs.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="atlas">The glyph atlas.</param>
    /// <returns>The laid-out glyphs</returns>
    public static Model.TextLayoutResult Layout(string text, Model.GlyphAtlas atlas) =>
        Layout(new TextLayoutOptions { Text = text, Atlas = atlas });

    /// <summary>
    /// Lay out text against a bitmap glyph atlas and return positioned glyphs.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="atlas">The glyph atlas.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The laid-out glyphs</returns>
    public static Model.TextLayoutResult Layout(string text, Model.GlyphAtlas atlas, TextLayoutOptions options)
    {
        options.Text = text;
        options.Atlas = atlas;
        return Layout(options);
    }

    /// <summary>
    /// Lay out text against a bitmap glyph atlas and return positioned glyphs.
    /// </summary>
    /// <param name="options">A text layout/plane request.</param>
    /// <returns>The laid-out glyphs</returns>
    public static Model.TextLayoutResult Layout(TextLayoutOptions options) => Api.Layout(new Model.TextLayoutRequest(atlas: options.Atlas, layoutOptions: options.LayoutOptions, text: options.Text));

    /// <summary>
    /// Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <returns>The measured layout</returns>
    public static Model.TextMetrics Measure(string text) =>
        Measure(new TextMeasureOptions { Text = text });

    /// <summary>
    /// Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="style">The style.</param>
    /// <returns>The measured layout</returns>
    public static Model.TextMetrics Measure(string text, Model.TextStyle style) =>
        Measure(new TextMeasureOptions { Text = text, Style = style });

    /// <summary>
    /// Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.
    /// </summary>
    /// <param name="options">A request to measure a text without rendering it.</param>
    /// <returns>The measured layout</returns>
    public static Model.TextMetrics Measure(TextMeasureOptions options) => Api.Measure(new Model.TextMeasureRequest(style: options.Style, text: options.Text));

    /// <summary>
    /// Create a 3D text node ready to add to a scene from laid-out glyphs.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="atlas">The glyph atlas.</param>
    /// <returns>A text node ready for a scene</returns>
    public static Model.Node3d Plane(string text, Model.GlyphAtlas atlas) =>
        Plane(new TextLayoutOptions { Text = text, Atlas = atlas });

    /// <summary>
    /// Create a 3D text node ready to add to a scene from laid-out glyphs.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="atlas">The glyph atlas.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>A text node ready for a scene</returns>
    public static Model.Node3d Plane(string text, Model.GlyphAtlas atlas, TextLayoutOptions options)
    {
        options.Text = text;
        options.Atlas = atlas;
        return Plane(options);
    }

    /// <summary>
    /// Create a 3D text node ready to add to a scene from laid-out glyphs.
    /// </summary>
    /// <param name="options">A text layout/plane request.</param>
    /// <returns>A text node ready for a scene</returns>
    public static Model.Node3d Plane(TextLayoutOptions options) => Api.Plane(new Model.TextLayoutRequest(atlas: options.Atlas, layoutOptions: options.LayoutOptions, text: options.Text));

    /// <summary>
    /// Render a whole text into one image with a font, style and image effects.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <returns>The rendered image and its layout</returns>
    public static Model.TextImage Render(string text, string output) =>
        Render(new TextRenderOptions { Text = text, Output = output });

    /// <summary>
    /// Render a whole text into one image with a font, style and image effects.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="output">The output image path (its extension selects the format).</param>
    /// <param name="style">The style.</param>
    /// <returns>The rendered image and its layout</returns>
    public static Model.TextImage Render(string text, string output, Model.TextStyle style) =>
        Render(new TextRenderOptions { Text = text, Output = output, Style = style });

    /// <summary>
    /// Render a whole text into one image with a font, style and image effects.
    /// </summary>
    /// <param name="options">A request to render a whole text into one image.</param>
    /// <returns>The rendered image and its layout</returns>
    public static Model.TextImage Render(TextRenderOptions options) => Api.Render(new Model.TextRenderRequest(output: options.Output, style: options.Style, text: options.Text));

    /// <summary>
    /// Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="directory">The output folder for the unit images.</param>
    /// <returns>The rendered units and the layout</returns>
    public static Model.TextUnitsResult RenderUnits(string text, string directory) =>
        RenderUnits(new TextUnitsOptions { Text = text, Directory = directory });

    /// <summary>
    /// Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="directory">The output folder for the unit images.</param>
    /// <param name="unit">How the text is split.</param>
    /// <returns>The rendered units and the layout</returns>
    public static Model.TextUnitsResult RenderUnits(string text, string directory, Model.TextUnit? unit) =>
        RenderUnits(new TextUnitsOptions { Text = text, Directory = directory, Unit = unit });

    /// <summary>
    /// Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="directory">The output folder for the unit images.</param>
    /// <param name="unit">How the text is split.</param>
    /// <param name="style">The style.</param>
    /// <returns>The rendered units and the layout</returns>
    public static Model.TextUnitsResult RenderUnits(string text, string directory, Model.TextUnit? unit, Model.TextStyle style) =>
        RenderUnits(new TextUnitsOptions { Text = text, Directory = directory, Unit = unit, Style = style });

    /// <summary>
    /// Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
    /// </summary>
    /// <param name="text">The text.</param>
    /// <param name="directory">The output folder for the unit images.</param>
    /// <param name="unit">How the text is split.</param>
    /// <param name="style">The style.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The rendered units and the layout</returns>
    public static Model.TextUnitsResult RenderUnits(string text, string directory, Model.TextUnit? unit, Model.TextStyle style, TextUnitsOptions options)
    {
        options.Text = text;
        options.Directory = directory;
        options.Unit = unit;
        options.Style = style;
        return RenderUnits(options);
    }

    /// <summary>
    /// Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
    /// </summary>
    /// <param name="options">A request to render each unit of a text into its own cached image.</param>
    /// <returns>The rendered units and the layout</returns>
    public static Model.TextUnitsResult RenderUnits(TextUnitsOptions options) => Api.RenderUnits(new Model.TextUnitsRequest(cache: options.Cache, cleanup: options.Cleanup, directory: options.Directory, prefix: options.Prefix, style: options.Style, text: options.Text, unit: options.Unit));
}
