package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Triangle2dAPI;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Triangle2dCreateRequest;
import moe.tochi.osbtk.client.Triangle2dCreateOptions;
import java.util.List;

/**
 * The OsbClient `Triangle2d` client.
 */
public final class Triangle2d {
    private final Triangle2dAPI api;

    /**
     * Creates a Triangle2d OsbClient.
     *
     * @param api the Triangle2d API
     */
    public Triangle2d(Triangle2dAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Triangle2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Triangle2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Triangle2d;
    }

    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     *
     * @return A new 2D triangle node
     */
    public moe.tochi.osbtk.model.Node2dInput create(String texturePath) throws ApiException {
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
    public moe.tochi.osbtk.model.Node2dInput create(String texturePath, List<Double> bitmapSize) throws ApiException {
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
    public moe.tochi.osbtk.model.Node2dInput create(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return create(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @return A new 2D triangle node
     */
    public moe.tochi.osbtk.model.Node2dInput create(Triangle2dCreateOptions options) throws ApiException {
        return api.create(new Triangle2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }
}
