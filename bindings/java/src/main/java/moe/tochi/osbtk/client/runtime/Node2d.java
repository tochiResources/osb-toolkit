package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Node2dAPI;
import java.util.List;

/**
 * The OsbClient `Node2d` client.
 */
public class Node2d extends moe.tochi.osbtk.client.base.runtime.Node2d implements AutoCloseable {
    /**
     * Creates a new `Node2d` client.
     */
    public Node2d() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Node2d` client using the given API client.
     */
    public Node2d(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Node2d(ClientLease lease) {
        super(new Node2dAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Node2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Node2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Node2d;
    }

}
