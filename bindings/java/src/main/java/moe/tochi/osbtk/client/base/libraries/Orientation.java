package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.OrientationAPI;
import moe.tochi.osbtk.model.OrientationResolveRequest;
import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.ResolvedSpriteOutput;
import moe.tochi.osbtk.model.SpriteOrientationInput;
import moe.tochi.osbtk.client.OrientationResolveOptions;
import java.util.List;

/**
 * The abstract OsbClient `Orientation` base client.
 */
public abstract class Orientation implements AutoCloseable {
    private final OrientationAPI api;

    /**
     * Creates a Orientation base client.
     *
     * @param api the Orientation API
     */
    protected Orientation(OrientationAPI api) {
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
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param context The projected sprite context.
     * @param orientation The orientation algorithm.
     *
     * @return The resolved screen rotation and scale
     */
    public moe.tochi.osbtk.model.ResolvedSpriteOutput resolve(ProjectionContextInput context, SpriteOrientationInput orientation) throws ApiException {
        return resolve(OrientationResolveOptions.builder().context(context).orientation(orientation).build());
    }

    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param options Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @return The resolved screen rotation and scale
     */
    public moe.tochi.osbtk.model.ResolvedSpriteOutput resolve(OrientationResolveOptions options) throws ApiException {
        return api.resolve(new OrientationResolveRequest()
            .context(options.context)
            .orientation(options.orientation));
    }
}
