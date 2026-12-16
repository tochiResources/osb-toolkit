package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Triangle3dAPI;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Triangle3dCreateRequest;
import moe.tochi.osbtk.client.Triangle3dCreateOptions;
import java.util.List;

/**
 * The abstract stateless OsbClient `Triangle3d` base client.
 */
public abstract class Triangle3d extends Sprite3d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     *
     * @return A new 3D triangle node
     */
    public static moe.tochi.osbtk.model.Node3d create(String texturePath) throws ApiException {
        return create(Triangle3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 3D triangle node
     */
    public static moe.tochi.osbtk.model.Node3d create(String texturePath, List<Double> bitmapSize) throws ApiException {
        return create(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     *
     * @return A new 3D triangle node
     */
    public static moe.tochi.osbtk.model.Node3d create(String texturePath, List<Double> bitmapSize, String name) throws ApiException {
        return create(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).build());
    }

    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @return A new 3D triangle node
     */
    public static moe.tochi.osbtk.model.Node3d create(String texturePath, List<Double> bitmapSize, String name, Integer origin) throws ApiException {
        return create(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).origin(origin).build());
    }

    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @return A new 3D triangle node
     */
    public static moe.tochi.osbtk.model.Node3d create(Triangle3dCreateOptions options) throws ApiException {
        return new Triangle3dAPI(configuration()).create(new Triangle3dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }
}
