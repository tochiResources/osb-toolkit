package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.KeyframeAPI;
import java.util.List;

/**
 * The OsbClient `Keyframe` client.
 */
public class Keyframe extends moe.tochi.osbtk.client.base.core.Keyframe implements AutoCloseable {
    /**
     * Creates a new `Keyframe` client.
     */
    public Keyframe() {
        this(ClientSessions.stateless(null));
    }

    /**
     * Creates a new `Keyframe` client using the given API client.
     */
    public Keyframe(ApiClient apiClient) {
        this(ClientSessions.stateless(apiClient));
    }

    private Keyframe(ClientLease lease) {
        super(new KeyframeAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Keyframe` client.
     *
     * @param value the value to test
     * @return true when the value is a `Keyframe` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Keyframe;
    }

}
