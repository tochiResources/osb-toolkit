package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.AudioAPI;
import java.util.List;

/**
 * The OsbClient `Audio` client.
 */
public class Audio extends moe.tochi.osbtk.client.base.runtime.Audio implements AutoCloseable {
    /**
     * Creates a new `Audio` client bound to a live native runtime.
     */
    public Audio() {
        this(ClientSessions.runtime(null, 640.0, 480.0));
    }

    /**
     * Creates a new `Audio` client using the given API client.
     */
    public Audio(ApiClient apiClient) {
        this(ClientSessions.runtime(apiClient, 640.0, 480.0));
    }

    private Audio(ClientLease lease) {
        super(new AudioAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Audio` client.
     *
     * @param value the value to test
     * @return true when the value is a `Audio` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Audio;
    }

}
