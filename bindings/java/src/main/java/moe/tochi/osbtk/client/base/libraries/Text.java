package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.TextAPI;
import moe.tochi.osbtk.model.GlyphAtlasInput;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.TextLayoutRequest;
import moe.tochi.osbtk.model.TextLayoutResult;
import moe.tochi.osbtk.model.TextOptionsInput;
import moe.tochi.osbtk.client.TextLayoutOptions;
import java.util.List;

/**
 * The stateless OsbClient `Text` base client.
 */
public class Text {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Text` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static TextAPI api() {
        return new TextAPI(configuration());
    }

    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     *
     * @return The laid-out glyphs
     */
    public static moe.tochi.osbtk.model.TextLayoutResult layout(GlyphAtlasInput atlas, String text) throws ApiException {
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
    public static moe.tochi.osbtk.model.TextLayoutResult layout(GlyphAtlasInput atlas, String text, TextOptionsInput layoutOptions) throws ApiException {
        return layout(TextLayoutOptions.builder().atlas(atlas).text(text).layoutOptions(layoutOptions).build());
    }

    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @return The laid-out glyphs
     */
    public static moe.tochi.osbtk.model.TextLayoutResult layout(TextLayoutOptions options) throws ApiException {
        return api().layout(new TextLayoutRequest()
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
    public static moe.tochi.osbtk.model.Node3dInput plane(GlyphAtlasInput atlas, String text) throws ApiException {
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
    public static moe.tochi.osbtk.model.Node3dInput plane(GlyphAtlasInput atlas, String text, TextOptionsInput layoutOptions) throws ApiException {
        return plane(TextLayoutOptions.builder().atlas(atlas).text(text).layoutOptions(layoutOptions).build());
    }

    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @return A text node ready for a scene
     */
    public static moe.tochi.osbtk.model.Node3dInput plane(TextLayoutOptions options) throws ApiException {
        return api().plane(new TextLayoutRequest()
            .atlas(options.atlas)
            .layoutOptions(options.layoutOptions)
            .text(options.text));
    }
}
