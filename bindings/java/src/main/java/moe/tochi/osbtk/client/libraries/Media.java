package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.MediaAPI;
import java.util.List;

/**
 * The OsbClient `Media` client.
 */
public class Media extends moe.tochi.osbtk.client.base.libraries.Media implements AutoCloseable {
    /**
     * Creates a new `Media` client.
     */
    public Media() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Media` client using the given API client.
     */
    public Media(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Media(ClientLease lease) {
        super(new MediaAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Media` client.
     *
     * @param value the value to test
     * @return true when the value is a `Media` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Media;
    }

}
