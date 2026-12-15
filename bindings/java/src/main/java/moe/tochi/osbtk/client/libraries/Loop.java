package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.LoopAPI;
import java.util.List;

/**
 * The OsbClient `Loop` client.
 */
public class Loop extends moe.tochi.osbtk.client.base.libraries.Loop implements AutoCloseable {
    /**
     * Creates a new `Loop` client.
     */
    public Loop() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Loop` client using the given API client.
     */
    public Loop(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Loop(ClientLease lease) {
        super(new LoopAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Loop` client.
     *
     * @param value the value to test
     * @return true when the value is a `Loop` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Loop;
    }

}
