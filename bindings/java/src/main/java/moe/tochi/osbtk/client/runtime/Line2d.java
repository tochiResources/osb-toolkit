package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Line2dAPI;
import java.util.List;

/**
 * The OsbClient `Line2d` client.
 */
public class Line2d extends moe.tochi.osbtk.client.base.runtime.Line2d implements AutoCloseable {
    /**
     * Creates a new `Line2d` client.
     */
    public Line2d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Line2d` client using the given API client.
     */
    public Line2d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Line2d(ClientLease lease) {
        super(new Line2dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Line2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Line2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Line2d;
    }

}
