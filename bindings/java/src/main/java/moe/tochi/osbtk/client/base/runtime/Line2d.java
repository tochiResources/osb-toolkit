package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Line2dAPI;
import moe.tochi.osbtk.model.Line2dCreateRequest;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.client.Line2dCreateOptions;
import java.util.List;

/**
 * The stateless OsbClient `Line2d` base client.
 */
public class Line2d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Line2d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Line2dAPI api() {
        return new Line2dAPI(configuration());
    }

    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     *
     * @return A new 2D line node
     */
    public static moe.tochi.osbtk.model.Node2d create(String texturePath) throws ApiException {
        return create(Line2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 2D line node
     */
    public static moe.tochi.osbtk.model.Node2d create(String texturePath, List<Double> bitmapSize) throws ApiException {
        return create(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @return A new 2D line node
     */
    public static moe.tochi.osbtk.model.Node2d create(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return create(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     * @param name An optional line node name for generator lookups.
     *
     * @return A new 2D line node
     */
    public static moe.tochi.osbtk.model.Node2d create(String texturePath, List<Double> bitmapSize, OsbOrigin origin, String name) throws ApiException {
        return create(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @return A new 2D line node
     */
    public static moe.tochi.osbtk.model.Node2d create(Line2dCreateOptions options) throws ApiException {
        return api().create(new Line2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }
}
