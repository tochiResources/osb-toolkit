package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ImageGenAPI;
import java.util.List;

/**
 * The OsbClient `ImageGen` client.
 */
public class ImageGen extends moe.tochi.osbtk.client.base.libraries.ImageGen implements AutoCloseable {
    /**
     * Creates a new `ImageGen` client.
     */
    public ImageGen() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `ImageGen` client using the given API client.
     */
    public ImageGen(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private ImageGen(ClientLease lease) {
        super(new ImageGenAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `ImageGen` client.
     *
     * @param value the value to test
     * @return true when the value is a `ImageGen` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof ImageGen;
    }

}
