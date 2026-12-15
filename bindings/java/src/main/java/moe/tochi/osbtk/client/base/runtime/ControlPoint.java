package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.ControlPointAPI;
import moe.tochi.osbtk.model.ControlPointValueRequest;
import moe.tochi.osbtk.client.ControlPointValueOptions;
import java.util.List;

/**
 * The abstract OsbClient `ControlPoint` base client.
 */
public abstract class ControlPoint implements AutoCloseable {
    private final ControlPointAPI api;

    /**
     * Creates a ControlPoint base client.
     *
     * @param api the ControlPoint API
     */
    protected ControlPoint(ControlPointAPI api) {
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
     * Return the control point's effective beats per minute.
     *
     * @param options A property query against a control point.
     *
     * @return The BPM for the control point
     */
    public double bpm(ControlPointValueOptions options) throws ApiException {
        return api.bpm(new ControlPointValueRequest()
            .controlPoint(options.controlPoint)).getValue();
    }

    /**
     * Return whether the control point is inherited rather than a red timing point.
     *
     * @param options A property query against a control point.
     *
     * @return Whether the control point is inherited
     */
    public boolean isInherited(ControlPointValueOptions options) throws ApiException {
        return api.isInherited(new ControlPointValueRequest()
            .controlPoint(options.controlPoint)).getValue();
    }
}
