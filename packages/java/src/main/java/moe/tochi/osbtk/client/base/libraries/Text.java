package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.TextAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.GlyphAtlas;
import moe.tochi.osbtk.model.ImageOptions;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.TextAlign;
import moe.tochi.osbtk.model.TextDirection;
import moe.tochi.osbtk.model.TextFont;
import moe.tochi.osbtk.model.TextImage;
import moe.tochi.osbtk.model.TextJustify;
import moe.tochi.osbtk.model.TextKernRun;
import moe.tochi.osbtk.model.TextLayoutRequest;
import moe.tochi.osbtk.model.TextLayoutResult;
import moe.tochi.osbtk.model.TextMeasureRequest;
import moe.tochi.osbtk.model.TextMetrics;
import moe.tochi.osbtk.model.TextOptions;
import moe.tochi.osbtk.model.TextRenderRequest;
import moe.tochi.osbtk.model.TextStyle;
import moe.tochi.osbtk.model.TextStyleCreateRequest;
import moe.tochi.osbtk.model.TextStyleRun;
import moe.tochi.osbtk.model.TextUnit;
import moe.tochi.osbtk.model.TextUnitsRequest;
import moe.tochi.osbtk.model.TextUnitsResult;
import moe.tochi.osbtk.client.TextLayoutOptions;
import moe.tochi.osbtk.client.TextMeasureOptions;
import moe.tochi.osbtk.client.TextRenderOptions;
import moe.tochi.osbtk.client.TextStyleCreateOptions;
import moe.tochi.osbtk.client.TextUnitsOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Text` base client.
 */
public abstract class Text {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @return The text style
     */
    public static moe.tochi.osbtk.model.TextStyle createStyle() throws ApiException {
        return createStyle(TextStyleCreateOptions.builder().build());
    }

    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @param size The font size in pixels (the em height).
     *
     * @return The text style
     */
    public static moe.tochi.osbtk.model.TextStyle createStyle(Double size) throws ApiException {
        return createStyle(TextStyleCreateOptions.builder().size(size).build());
    }

    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @param size The font size in pixels (the em height).
     * @param color The fill color.
     *
     * @return The text style
     */
    public static moe.tochi.osbtk.model.TextStyle createStyle(Double size, Color4 color) throws ApiException {
        return createStyle(TextStyleCreateOptions.builder().size(size).color(color).build());
    }

    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @param size The font size in pixels (the em height).
     * @param color The fill color.
     * @param font The font.
     *
     * @return The text style
     */
    public static moe.tochi.osbtk.model.TextStyle createStyle(Double size, Color4 color, TextFont font) throws ApiException {
        return createStyle(TextStyleCreateOptions.builder().size(size).color(color).font(font).build());
    }

    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @param size The font size in pixels (the em height).
     * @param color The fill color.
     * @param font The font.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The text style
     */
    public static moe.tochi.osbtk.model.TextStyle createStyle(Double size, Color4 color, TextFont font, TextStyleCreateOptions.Builder options) throws ApiException {
        return createStyle(options.size(size).color(color).font(font).build());
    }

    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @param options A request to create a text style with defaults filled in.
     *
     * @return The text style
     */
    public static moe.tochi.osbtk.model.TextStyle createStyle(TextStyleCreateOptions options) throws ApiException {
        return new TextAPI(configuration()).createStyle(new TextStyleCreateRequest()
            .align(options.align)
            .boxHeight(options.boxHeight)
            .boxWidth(options.boxWidth)
            .color(options.color)
            .direction(options.direction)
            .effects(options.effects)
            .font(options.font)
            .justify(options.justify)
            .kerning(options.kerning)
            .letterSpacing(options.letterSpacing)
            .lineHeight(options.lineHeight)
            .maxWidth(options.maxWidth)
            .padding(options.padding)
            .runs(options.runs)
            .size(options.size)
            .wordSpacing(options.wordSpacing));
    }

    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param text The text.
     * @param atlas The glyph atlas.
     *
     * @return The laid-out glyphs
     */
    public static moe.tochi.osbtk.model.TextLayoutResult layout(String text, GlyphAtlas atlas) throws ApiException {
        return layout(TextLayoutOptions.builder().text(text).atlas(atlas).build());
    }

    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param text The text.
     * @param atlas The glyph atlas.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The laid-out glyphs
     */
    public static moe.tochi.osbtk.model.TextLayoutResult layout(String text, GlyphAtlas atlas, TextLayoutOptions.Builder options) throws ApiException {
        return layout(options.text(text).atlas(atlas).build());
    }

    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @return The laid-out glyphs
     */
    public static moe.tochi.osbtk.model.TextLayoutResult layout(TextLayoutOptions options) throws ApiException {
        return new TextAPI(configuration()).layout(new TextLayoutRequest()
            .atlas(options.atlas)
            .layoutOptions(options.layoutOptions)
            .text(options.text));
    }

    /**
     * Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.
     *
     * @param text The text.
     *
     * @return The measured layout
     */
    public static moe.tochi.osbtk.model.TextMetrics measure(String text) throws ApiException {
        return measure(TextMeasureOptions.builder().text(text).build());
    }

    /**
     * Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.
     *
     * @param text The text.
     * @param style The style.
     *
     * @return The measured layout
     */
    public static moe.tochi.osbtk.model.TextMetrics measure(String text, TextStyle style) throws ApiException {
        return measure(TextMeasureOptions.builder().text(text).style(style).build());
    }

    /**
     * Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.
     *
     * @param options A request to measure a text without rendering it.
     *
     * @return The measured layout
     */
    public static moe.tochi.osbtk.model.TextMetrics measure(TextMeasureOptions options) throws ApiException {
        return new TextAPI(configuration()).measure(new TextMeasureRequest()
            .style(options.style)
            .text(options.text));
    }

    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param text The text.
     * @param atlas The glyph atlas.
     *
     * @return A text node ready for a scene
     */
    public static moe.tochi.osbtk.model.Node3d plane(String text, GlyphAtlas atlas) throws ApiException {
        return plane(TextLayoutOptions.builder().text(text).atlas(atlas).build());
    }

    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param text The text.
     * @param atlas The glyph atlas.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return A text node ready for a scene
     */
    public static moe.tochi.osbtk.model.Node3d plane(String text, GlyphAtlas atlas, TextLayoutOptions.Builder options) throws ApiException {
        return plane(options.text(text).atlas(atlas).build());
    }

    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @return A text node ready for a scene
     */
    public static moe.tochi.osbtk.model.Node3d plane(TextLayoutOptions options) throws ApiException {
        return new TextAPI(configuration()).plane(new TextLayoutRequest()
            .atlas(options.atlas)
            .layoutOptions(options.layoutOptions)
            .text(options.text));
    }

    /**
     * Render a whole text into one image with a font, style and image effects.
     *
     * @param text The text.
     * @param output The output image path (its extension selects the format).
     *
     * @return The rendered image and its layout
     */
    public static moe.tochi.osbtk.model.TextImage render(String text, String output) throws ApiException {
        return render(TextRenderOptions.builder().text(text).output(output).build());
    }

    /**
     * Render a whole text into one image with a font, style and image effects.
     *
     * @param text The text.
     * @param output The output image path (its extension selects the format).
     * @param style The style.
     *
     * @return The rendered image and its layout
     */
    public static moe.tochi.osbtk.model.TextImage render(String text, String output, TextStyle style) throws ApiException {
        return render(TextRenderOptions.builder().text(text).output(output).style(style).build());
    }

    /**
     * Render a whole text into one image with a font, style and image effects.
     *
     * @param options A request to render a whole text into one image.
     *
     * @return The rendered image and its layout
     */
    public static moe.tochi.osbtk.model.TextImage render(TextRenderOptions options) throws ApiException {
        return new TextAPI(configuration()).render(new TextRenderRequest()
            .output(options.output)
            .style(options.style)
            .text(options.text));
    }

    /**
     * Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
     *
     * @param text The text.
     * @param directory The output folder for the unit images.
     *
     * @return The rendered units and the layout
     */
    public static moe.tochi.osbtk.model.TextUnitsResult renderUnits(String text, String directory) throws ApiException {
        return renderUnits(TextUnitsOptions.builder().text(text).directory(directory).build());
    }

    /**
     * Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
     *
     * @param text The text.
     * @param directory The output folder for the unit images.
     * @param unit How the text is split.
     *
     * @return The rendered units and the layout
     */
    public static moe.tochi.osbtk.model.TextUnitsResult renderUnits(String text, String directory, TextUnit unit) throws ApiException {
        return renderUnits(TextUnitsOptions.builder().text(text).directory(directory).unit(unit).build());
    }

    /**
     * Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
     *
     * @param text The text.
     * @param directory The output folder for the unit images.
     * @param unit How the text is split.
     * @param style The style.
     *
     * @return The rendered units and the layout
     */
    public static moe.tochi.osbtk.model.TextUnitsResult renderUnits(String text, String directory, TextUnit unit, TextStyle style) throws ApiException {
        return renderUnits(TextUnitsOptions.builder().text(text).directory(directory).unit(unit).style(style).build());
    }

    /**
     * Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
     *
     * @param text The text.
     * @param directory The output folder for the unit images.
     * @param unit How the text is split.
     * @param style The style.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The rendered units and the layout
     */
    public static moe.tochi.osbtk.model.TextUnitsResult renderUnits(String text, String directory, TextUnit unit, TextStyle style, TextUnitsOptions.Builder options) throws ApiException {
        return renderUnits(options.text(text).directory(directory).unit(unit).style(style).build());
    }

    /**
     * Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
     *
     * @param options A request to render each unit of a text into its own cached image.
     *
     * @return The rendered units and the layout
     */
    public static moe.tochi.osbtk.model.TextUnitsResult renderUnits(TextUnitsOptions options) throws ApiException {
        return new TextAPI(configuration()).renderUnits(new TextUnitsRequest()
            .cache(options.cache)
            .cleanup(options.cleanup)
            .directory(options.directory)
            .prefix(options.prefix)
            .style(options.style)
            .text(options.text)
            .unit(options.unit));
    }
}
