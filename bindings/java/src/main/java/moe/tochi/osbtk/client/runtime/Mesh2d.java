package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Mesh2dAPI;
import moe.tochi.osbtk.model.Mesh2dCreateRequest;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.client.Mesh2dCreateOptions;
import java.util.List;

/**
 * The clean `Mesh2d` client.
 */
public final class Mesh2d {
    private final Mesh2dAPI api;

    public Mesh2d(Mesh2dAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Mesh2d;
    }

    /**
     * A `Mesh2d.create` request.
     *
     * @return A new 2D mesh node
     */
    public moe.tochi.osbtk.model.Node2dInput create() throws ApiException {
        return create(Mesh2dCreateOptions.builder().build());
    }

    /**
     * A `Mesh2d.create` request.
     *
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 2D mesh node
     */
    public moe.tochi.osbtk.model.Node2dInput create(List<Double> bitmapSize) throws ApiException {
        return create(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).build());
    }

    /**
     * A `Mesh2d.create` request.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     *
     * @return A new 2D mesh node
     */
    public moe.tochi.osbtk.model.Node2dInput create(List<Double> bitmapSize, String name) throws ApiException {
        return create(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).build());
    }

    /**
     * A `Mesh2d.create` request.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     *
     * @return A new 2D mesh node
     */
    public moe.tochi.osbtk.model.Node2dInput create(List<Double> bitmapSize, String name, OsbOrigin origin) throws ApiException {
        return create(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).origin(origin).build());
    }

    /**
     * A `Mesh2d.create` request.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     * @param texturePath The default texture path.
     *
     * @return A new 2D mesh node
     */
    public moe.tochi.osbtk.model.Node2dInput create(List<Double> bitmapSize, String name, OsbOrigin origin, String texturePath) throws ApiException {
        return create(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).origin(origin).texturePath(texturePath).build());
    }

    /**
     * A `Mesh2d.create` request.
     *
     * @param options A `Mesh2d.create` request.
     *
     * @return A new 2D mesh node
     */
    public moe.tochi.osbtk.model.Node2dInput create(Mesh2dCreateOptions options) throws ApiException {
        return api.create(new Mesh2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }
}
