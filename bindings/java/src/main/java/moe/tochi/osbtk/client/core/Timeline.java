package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.TimelineAPI;
import java.util.List;

/**
 * The OsbClient `Timeline` client.
 */
public class Timeline extends moe.tochi.osbtk.client.base.core.Timeline implements AutoCloseable {
    /**
     * Creates a new `Timeline` client.
     */
    public Timeline() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Timeline` client using the given API client.
     */
    public Timeline(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Timeline(ClientLease lease) {
        super(new TimelineAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Timeline` client.
     *
     * @param value the value to test
     * @return true when the value is a `Timeline` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Timeline;
    }

}
