package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Object3dAPI;
import java.util.List;

/**
 * The OsbClient `Object3d` client.
 */
public class Object3d extends moe.tochi.osbtk.client.base.runtime.Object3d implements AutoCloseable {
    /**
     * Creates a new `Object3d` client.
     */
    public Object3d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Object3d` client using the given API client.
     */
    public Object3d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Object3d(ClientLease lease) {
        super(new Object3dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Object3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Object3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Object3d;
    }

}
