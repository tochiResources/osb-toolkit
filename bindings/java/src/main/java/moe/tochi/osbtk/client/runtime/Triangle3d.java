package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Triangle3dAPI;
import java.util.List;

/**
 * The OsbClient `Triangle3d` client.
 */
public class Triangle3d extends moe.tochi.osbtk.client.base.runtime.Triangle3d implements AutoCloseable {
    /**
     * Creates a new `Triangle3d` client.
     */
    public Triangle3d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Triangle3d` client using the given API client.
     */
    public Triangle3d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Triangle3d(ClientLease lease) {
        super(new Triangle3dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Triangle3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Triangle3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Triangle3d;
    }

}
