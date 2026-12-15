package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Mesh2dAPI;
import java.util.List;

/**
 * The OsbClient `Mesh2d` client.
 */
public class Mesh2d extends moe.tochi.osbtk.client.base.runtime.Mesh2d implements AutoCloseable {
    /**
     * Creates a new `Mesh2d` client.
     */
    public Mesh2d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Mesh2d` client using the given API client.
     */
    public Mesh2d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Mesh2d(ClientLease lease) {
        super(new Mesh2dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Mesh2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Mesh2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Mesh2d;
    }

}
