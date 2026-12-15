package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.AnimationAPI;
import java.util.List;

/**
 * The OsbClient `Animation` client.
 */
public class Animation extends moe.tochi.osbtk.client.base.runtime.Animation implements AutoCloseable {
    /**
     * Creates a new `Animation` client bound to a live native runtime.
     */
    public Animation() {
        this(ClientSessions.runtime(null, 640.0, 480.0), 0, 0);
    }

    /**
     * Creates a new `Animation` client using the given API client.
     */
    public Animation(ApiClient apiClient) {
        this(ClientSessions.runtime(apiClient, 640.0, 480.0), 0, 0);
    }

    /**
     * Creates a new `Animation` client bound to a layer/sprite handle pair.
     */
    public Animation(ApiClient apiClient, int layer, int sprite) {
        this(ClientSessions.runtime(apiClient, 640.0, 480.0), layer, sprite);
    }

    private Animation(ClientLease lease, int layer, int sprite) {
        super(new AnimationAPI(lease.apiClient()), layer, sprite);
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Animation` client.
     *
     * @param value the value to test
     * @return true when the value is a `Animation` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Animation;
    }

}
