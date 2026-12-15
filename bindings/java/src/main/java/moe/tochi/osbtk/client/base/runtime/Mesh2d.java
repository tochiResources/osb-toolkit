package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.Mesh2dAPI;
import moe.tochi.osbtk.model.Mesh2dCreateRequest;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.client.Mesh2dCreateOptions;
import java.util.List;

/**
 * The abstract OsbClient `Mesh2d` base client.
 */
public abstract class Mesh2d implements AutoCloseable {
    private final Mesh2dAPI api;

    /**
     * Creates a Mesh2d base client.
     *
     * @param api the Mesh2d API
     */
    protected Mesh2d(Mesh2dAPI api) {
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
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @return A new 2D mesh node
     */
    public moe.tochi.osbtk.model.Node2dInput create() throws ApiException {
        return create(Mesh2dCreateOptions.builder().build());
    }

    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 2D mesh node
     */
    public moe.tochi.osbtk.model.Node2dInput create(List<Double> bitmapSize) throws ApiException {
        return create(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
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
     * Create a 2D mesh node with optional texture, origin and bitmap size.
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
     * Create a 2D mesh node with optional texture, origin and bitmap size.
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
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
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
