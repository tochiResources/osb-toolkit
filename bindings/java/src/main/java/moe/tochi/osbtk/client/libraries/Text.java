package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.TextAPI;
import moe.tochi.osbtk.model.GlyphAtlasInput;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.TextLayoutRequest;
import moe.tochi.osbtk.model.TextLayoutResult;
import moe.tochi.osbtk.model.TextOptionsInput;
import moe.tochi.osbtk.client.TextLayoutOptions;
import java.util.List;

/**
 * The OsbClient `Text` client.
 */
public final class Text {
    private final TextAPI api;

    /**
     * Creates a Text OsbClient.
     *
     * @param api the Text API
     */
    public Text(TextAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Text` client.
     *
     * @param value the value to test
     * @return true when the value is a `Text` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Text;
    }

    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     *
     * @return The laid-out glyphs
     */
    public moe.tochi.osbtk.model.TextLayoutResult layout(GlyphAtlasInput atlas, String text) throws ApiException {
        return layout(TextLayoutOptions.builder().atlas(atlas).text(text).build());
    }

    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     * @param layoutOptions The layout options.
     *
     * @return The laid-out glyphs
     */
    public moe.tochi.osbtk.model.TextLayoutResult layout(GlyphAtlasInput atlas, String text, TextOptionsInput layoutOptions) throws ApiException {
        return layout(TextLayoutOptions.builder().atlas(atlas).text(text).layoutOptions(layoutOptions).build());
    }

    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @return The laid-out glyphs
     */
    public moe.tochi.osbtk.model.TextLayoutResult layout(TextLayoutOptions options) throws ApiException {
        return api.layout(new TextLayoutRequest()
            .atlas(options.atlas)
            .layoutOptions(options.layoutOptions)
            .text(options.text));
    }

    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     *
     * @return A text node ready for a scene
     */
    public moe.tochi.osbtk.model.Node3dInput plane(GlyphAtlasInput atlas, String text) throws ApiException {
        return plane(TextLayoutOptions.builder().atlas(atlas).text(text).build());
    }

    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     * @param layoutOptions The layout options.
     *
     * @return A text node ready for a scene
     */
    public moe.tochi.osbtk.model.Node3dInput plane(GlyphAtlasInput atlas, String text, TextOptionsInput layoutOptions) throws ApiException {
        return plane(TextLayoutOptions.builder().atlas(atlas).text(text).layoutOptions(layoutOptions).build());
    }

    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @return A text node ready for a scene
     */
    public moe.tochi.osbtk.model.Node3dInput plane(TextLayoutOptions options) throws ApiException {
        return api.plane(new TextLayoutRequest()
            .atlas(options.atlas)
            .layoutOptions(options.layoutOptions)
            .text(options.text));
    }
}
