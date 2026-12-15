package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Line2dAPI;
import moe.tochi.osbtk.model.Line2dCreateRequest;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.client.Line2dCreateOptions;
import java.util.List;

/**
 * The OsbClient `Line2d` client.
 */
public final class Line2d {
    private final Line2dAPI api;

    /**
     * Creates a Line2d OsbClient.
     *
     * @param api the Line2d API
     */
    public Line2d(Line2dAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Line2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Line2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Line2d;
    }

    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     *
     * @return A new 2D line node
     */
    public moe.tochi.osbtk.model.Node2dInput create(String texturePath) throws ApiException {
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
    public moe.tochi.osbtk.model.Node2dInput create(String texturePath, List<Double> bitmapSize) throws ApiException {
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
    public moe.tochi.osbtk.model.Node2dInput create(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return create(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @return A new 2D line node
     */
    public moe.tochi.osbtk.model.Node2dInput create(Line2dCreateOptions options) throws ApiException {
        return api.create(new Line2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }
}
