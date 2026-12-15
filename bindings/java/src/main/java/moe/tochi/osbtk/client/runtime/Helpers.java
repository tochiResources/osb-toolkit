package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.HelpersAPI;
import java.util.List;

/**
 * The OsbClient `Helpers` client.
 */
public class Helpers extends moe.tochi.osbtk.client.base.runtime.Helpers implements AutoCloseable {
    /**
     * Creates a new `Helpers` client.
     */
    public Helpers() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Helpers` client using the given API client.
     */
    public Helpers(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Helpers(ClientLease lease) {
        super(new HelpersAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Helpers` client.
     *
     * @param value the value to test
     * @return true when the value is a `Helpers` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Helpers;
    }

}
