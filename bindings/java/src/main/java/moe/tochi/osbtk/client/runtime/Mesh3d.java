package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Mesh3dAPI;
import java.util.List;

/**
 * The OsbClient `Mesh3d` client.
 */
public class Mesh3d extends moe.tochi.osbtk.client.base.runtime.Mesh3d implements AutoCloseable {
    /**
     * Creates a new `Mesh3d` client.
     */
    public Mesh3d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Mesh3d` client using the given API client.
     */
    public Mesh3d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Mesh3d(ClientLease lease) {
        super(new Mesh3dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Mesh3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Mesh3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Mesh3d;
    }

}
