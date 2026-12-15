package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.TimelineContextAPI;
import java.util.List;

/**
 * The OsbClient `TimelineContext` client.
 */
public class TimelineContext extends moe.tochi.osbtk.client.base.runtime.TimelineContext implements AutoCloseable {
    /**
     * Creates a new `TimelineContext` client.
     */
    public TimelineContext() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `TimelineContext` client using the given API client.
     */
    public TimelineContext(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private TimelineContext(ClientLease lease) {
        super(new TimelineContextAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `TimelineContext` client.
     *
     * @param value the value to test
     * @return true when the value is a `TimelineContext` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof TimelineContext;
    }

}
