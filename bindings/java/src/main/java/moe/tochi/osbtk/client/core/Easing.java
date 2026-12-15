package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.EasingAPI;
import java.util.List;

/**
 * The OsbClient `Easing` client.
 */
public class Easing extends moe.tochi.osbtk.client.base.core.Easing implements AutoCloseable {
    /**
     * Creates a new `Easing` client.
     */
    public Easing() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Easing` client using the given API client.
     */
    public Easing(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Easing(ClientLease lease) {
        super(new EasingAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Easing` client.
     *
     * @param value the value to test
     * @return true when the value is a `Easing` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Easing;
    }

}
