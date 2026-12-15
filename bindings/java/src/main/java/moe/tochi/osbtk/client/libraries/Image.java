package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ImageAPI;
import java.util.List;

/**
 * The OsbClient `Image` client.
 */
public class Image extends moe.tochi.osbtk.client.base.libraries.Image implements AutoCloseable {
    /**
     * Creates a new `Image` client.
     */
    public Image() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Image` client using the given API client.
     */
    public Image(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Image(ClientLease lease) {
        super(new ImageAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Image` client.
     *
     * @param value the value to test
     * @return true when the value is a `Image` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Image;
    }

}
