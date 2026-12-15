package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ControlPointAPI;
import java.util.List;

/**
 * The OsbClient `ControlPoint` client.
 */
public class ControlPoint extends moe.tochi.osbtk.client.base.runtime.ControlPoint implements AutoCloseable {
    /**
     * Creates a new `ControlPoint` client.
     */
    public ControlPoint() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `ControlPoint` client using the given API client.
     */
    public ControlPoint(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private ControlPoint(ClientLease lease) {
        super(new ControlPointAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `ControlPoint` client.
     *
     * @param value the value to test
     * @return true when the value is a `ControlPoint` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof ControlPoint;
    }

}
