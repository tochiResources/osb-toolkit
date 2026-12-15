package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Scene3dAPI;
import java.util.List;

/**
 * The OsbClient `Scene3d` client.
 */
public class Scene3d extends moe.tochi.osbtk.client.base.runtime.Scene3d implements AutoCloseable {
    /**
     * Creates a new `Scene3d` client.
     */
    public Scene3d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Scene3d` client using the given API client.
     */
    public Scene3d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Scene3d(ClientLease lease) {
        super(new Scene3dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Scene3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Scene3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Scene3d;
    }

}
