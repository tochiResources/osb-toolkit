package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Triangle2dAPI;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Triangle2dCreateRequest;
import moe.tochi.osbtk.client.Triangle2dCreateOptions;
import java.util.List;

/**
 * The stateless OsbClient `Triangle2d` base client.
 */
public class Triangle2d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Triangle2d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Triangle2dAPI api() {
        return new Triangle2dAPI(configuration());
    }

    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     *
     * @return A new 2D triangle node
     */
    public static moe.tochi.osbtk.model.Node2d create(String texturePath) throws ApiException {
        return create(Triangle2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 2D triangle node
     */
    public static moe.tochi.osbtk.model.Node2d create(String texturePath, List<Double> bitmapSize) throws ApiException {
        return create(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @return A new 2D triangle node
     */
    public static moe.tochi.osbtk.model.Node2d create(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return create(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     * @param name An optional triangle node name for generator lookups.
     *
     * @return A new 2D triangle node
     */
    public static moe.tochi.osbtk.model.Node2d create(String texturePath, List<Double> bitmapSize, OsbOrigin origin, String name) throws ApiException {
        return create(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @return A new 2D triangle node
     */
    public static moe.tochi.osbtk.model.Node2d create(Triangle2dCreateOptions options) throws ApiException {
        return api().create(new Triangle2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }
}
