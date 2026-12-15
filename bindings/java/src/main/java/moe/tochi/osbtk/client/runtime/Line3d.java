package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Line3dAPI;
import java.util.List;

/**
 * The OsbClient `Line3d` client.
 */
public class Line3d extends moe.tochi.osbtk.client.base.runtime.Line3d implements AutoCloseable {
    /**
     * Creates a new `Line3d` client.
     */
    public Line3d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Line3d` client using the given API client.
     */
    public Line3d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Line3d(ClientLease lease) {
        super(new Line3dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Line3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Line3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Line3d;
    }

}
