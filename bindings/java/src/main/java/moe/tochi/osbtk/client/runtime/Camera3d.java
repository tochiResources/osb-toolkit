package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Camera3dAPI;
import java.util.List;

/**
 * The OsbClient `Camera3d` client.
 */
public class Camera3d extends moe.tochi.osbtk.client.base.runtime.Camera3d implements AutoCloseable {
    /**
     * Creates a new `Camera3d` client.
     */
    public Camera3d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Camera3d` client using the given API client.
     */
    public Camera3d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Camera3d(ClientLease lease) {
        super(new Camera3dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Camera3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Camera3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Camera3d;
    }

}
