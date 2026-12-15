package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.WorldAPI;
import java.util.List;

/**
 * The OsbClient `World` client.
 */
public class World extends moe.tochi.osbtk.client.base.runtime.World implements AutoCloseable {
    /**
     * Creates a new `World` client.
     */
    public World() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `World` client using the given API client.
     */
    public World(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private World(ClientLease lease) {
        super(new WorldAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `World` client.
     *
     * @param value the value to test
     * @return true when the value is a `World` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof World;
    }

}
