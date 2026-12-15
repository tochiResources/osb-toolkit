package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Node3dAPI;
import java.util.List;

/**
 * The OsbClient `Node3d` client.
 */
public class Node3d extends moe.tochi.osbtk.client.base.runtime.Node3d implements AutoCloseable {
    /**
     * Creates a new `Node3d` client.
     */
    public Node3d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Node3d` client using the given API client.
     */
    public Node3d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Node3d(ClientLease lease) {
        super(new Node3dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Node3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Node3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Node3d;
    }

}
