package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Triangle2dAPI;
import java.util.List;

/**
 * The OsbClient `Triangle2d` client.
 */
public class Triangle2d extends moe.tochi.osbtk.client.base.runtime.Triangle2d implements AutoCloseable {
    /**
     * Creates a new `Triangle2d` client.
     */
    public Triangle2d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Triangle2d` client using the given API client.
     */
    public Triangle2d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Triangle2d(ClientLease lease) {
        super(new Triangle2dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Triangle2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Triangle2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Triangle2d;
    }

}
