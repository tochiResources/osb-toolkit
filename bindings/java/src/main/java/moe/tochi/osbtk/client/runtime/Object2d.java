package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Object2dAPI;
import java.util.List;

/**
 * The OsbClient `Object2d` client.
 */
public class Object2d extends moe.tochi.osbtk.client.base.runtime.Object2d implements AutoCloseable {
    /**
     * Creates a new `Object2d` client.
     */
    public Object2d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Object2d` client using the given API client.
     */
    public Object2d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Object2d(ClientLease lease) {
        super(new Object2dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Object2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Object2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Object2d;
    }

}
