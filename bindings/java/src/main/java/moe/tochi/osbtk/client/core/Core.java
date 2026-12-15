package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.CoreAPI;
import java.util.List;

/**
 * The OsbClient `Core` client.
 */
public class Core extends moe.tochi.osbtk.client.base.core.Core implements AutoCloseable {
    /**
     * Creates a new `Core` client.
     */
    public Core() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Core` client using the given API client.
     */
    public Core(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Core(ClientLease lease) {
        super(new CoreAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Core` client.
     *
     * @param value the value to test
     * @return true when the value is a `Core` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Core;
    }

}
