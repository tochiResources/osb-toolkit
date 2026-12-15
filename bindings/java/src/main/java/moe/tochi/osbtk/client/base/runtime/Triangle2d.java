package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.Triangle2dAPI;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Triangle2dCreateRequest;
import moe.tochi.osbtk.client.Triangle2dCreateOptions;
import java.util.List;

/**
 * The abstract OsbClient `Triangle2d` base client.
 */
public abstract class Triangle2d implements AutoCloseable {
    private final Triangle2dAPI api;

    /**
     * Creates a Triangle2d base client.
     *
     * @param api the Triangle2d API
     */
    protected Triangle2d(Triangle2dAPI api) {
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
