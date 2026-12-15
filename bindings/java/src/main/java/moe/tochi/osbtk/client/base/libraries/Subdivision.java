package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.SubdivisionAPI;
import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.SpriteProjectionInput;
import moe.tochi.osbtk.model.SubdivisionRequest;
import moe.tochi.osbtk.model.SubdivisionResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.SubdivisionOptions;
import java.util.List;

/**
 * The abstract OsbClient `Subdivision` base client.
 */
public abstract class Subdivision implements AutoCloseable {
    private final SubdivisionAPI api;

    /**
     * Creates a Subdivision base client.
     *
     * @param api the Subdivision API
     */
    protected Subdivision(SubdivisionAPI api) {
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
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @param anchor The sprite anchor in local `0..1` space.
     * @param bitmapSize The source bitmap size.
     * @param context The projected sprite context.
     * @param projection The subdivision strategy.
     *
     * @return The subdivision cells
     */
    public moe.tochi.osbtk.model.SubdivisionResult sprite(List<Double> anchor, Vector2 bitmapSize, ProjectionContextInput context, SpriteProjectionInput projection) throws ApiException {
        return sprite(SubdivisionOptions.builder().anchor(anchor).bitmapSize(bitmapSize).context(context).projection(projection).build());
    }

    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @param options Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @return The subdivision cells
     */
    public moe.tochi.osbtk.model.SubdivisionResult sprite(SubdivisionOptions options) throws ApiException {
        return api.sprite(new SubdivisionRequest()
            .anchor(options.anchor)
            .bitmapSize(options.bitmapSize)
            .context(options.context)
            .projection(options.projection));
    }
}
