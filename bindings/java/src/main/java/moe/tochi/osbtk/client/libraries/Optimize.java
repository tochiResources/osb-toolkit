package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.OptimizeAPI;
import java.util.List;

/**
 * The OsbClient `Optimize` client.
 */
public class Optimize extends moe.tochi.osbtk.client.base.libraries.Optimize implements AutoCloseable {
    /**
     * Creates a new `Optimize` client.
     */
    public Optimize() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Optimize` client using the given API client.
     */
    public Optimize(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Optimize(ClientLease lease) {
        super(new OptimizeAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Optimize` client.
     *
     * @param value the value to test
     * @return true when the value is a `Optimize` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Optimize;
    }

}
