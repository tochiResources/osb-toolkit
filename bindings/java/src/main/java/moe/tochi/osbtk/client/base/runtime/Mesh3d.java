package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.Mesh3dAPI;
import moe.tochi.osbtk.model.Mesh3dCreateRequest;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import java.util.List;

/**
 * The abstract OsbClient `Mesh3d` base client.
 */
public abstract class Mesh3d implements AutoCloseable {
    private final Mesh3dAPI api;

    /**
     * Creates a Mesh3d base client.
     *
     * @param api the Mesh3d API
     */
    protected Mesh3d(Mesh3dAPI api) {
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
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput create() throws ApiException {
        return create(Mesh3dCreateOptions.builder().build());
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param name A label for debugging.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput create(String name) throws ApiException {
        return create(Mesh3dCreateOptions.builder().name(name).build());
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput create(Mesh3dCreateOptions options) throws ApiException {
        return api.create(new Mesh3dCreateRequest()
            .name(options.name));
    }
}
