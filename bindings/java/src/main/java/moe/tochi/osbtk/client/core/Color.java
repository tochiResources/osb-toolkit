package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ColorAPI;
import java.util.List;

/**
 * The OsbClient `Color` client.
 */
public class Color extends moe.tochi.osbtk.client.base.core.Color implements AutoCloseable {
    /**
     * Creates a new `Color` client.
     */
    public Color() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Color` client using the given API client.
     */
    public Color(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Color(ClientLease lease) {
        super(new ColorAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Color` client.
     *
     * @param value the value to test
     * @return true when the value is a `Color` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Color;
    }

}
