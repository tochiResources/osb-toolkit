package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.OriginAPI;
import java.util.List;

/**
 * The OsbClient `Origin` client.
 */
public class Origin extends moe.tochi.osbtk.client.base.core.Origin implements AutoCloseable {
    /**
     * Creates a new `Origin` client.
     */
    public Origin() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Origin` client using the given API client.
     */
    public Origin(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Origin(ClientLease lease) {
        super(new OriginAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Origin` client.
     *
     * @param value the value to test
     * @return true when the value is a `Origin` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Origin;
    }

}
