package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SubdivisionAPI;
import java.util.List;

/**
 * The OsbClient `Subdivision` client.
 */
public class Subdivision extends moe.tochi.osbtk.client.base.libraries.Subdivision implements AutoCloseable {
    /**
     * Creates a new `Subdivision` client.
     */
    public Subdivision() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Subdivision` client using the given API client.
     */
    public Subdivision(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Subdivision(ClientLease lease) {
        super(new SubdivisionAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Subdivision` client.
     *
     * @param value the value to test
     * @return true when the value is a `Subdivision` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Subdivision;
    }

}
