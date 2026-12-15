package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.TextAPI;
import moe.tochi.osbtk.model.GlyphAtlasInput;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.TextLayoutRequest;
import moe.tochi.osbtk.model.TextLayoutResult;
import moe.tochi.osbtk.model.TextOptionsInput;
import moe.tochi.osbtk.client.TextLayoutOptions;
import java.util.List;

/**
 * The abstract OsbClient `Text` base client.
 */
public abstract class Text implements AutoCloseable {
    private final TextAPI api;

    /**
     * Creates a Text base client.
     *
     * @param api the Text API
     */
    protected Text(TextAPI api) {
        this.api = api;
    }

    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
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
