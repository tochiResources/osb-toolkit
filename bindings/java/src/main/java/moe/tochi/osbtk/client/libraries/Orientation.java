package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.OrientationAPI;
import java.util.List;

/**
 * The OsbClient `Orientation` client.
 */
public class Orientation extends moe.tochi.osbtk.client.base.libraries.Orientation implements AutoCloseable {
    /**
     * Creates a new `Orientation` client.
     */
    public Orientation() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Orientation` client using the given API client.
     */
    public Orientation(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Orientation(ClientLease lease) {
        super(new OrientationAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Orientation` client.
     *
     * @param value the value to test
     * @return true when the value is a `Orientation` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Orientation;
    }

}
