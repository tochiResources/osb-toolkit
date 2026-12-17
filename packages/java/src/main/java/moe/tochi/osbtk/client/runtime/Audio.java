package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.AudioAPI;
import java.util.List;

/**
 * The abstract OsbClient `Audio` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public abstract class Audio extends moe.tochi.osbtk.client.base.runtime.Audio implements AutoCloseable {
    Audio(ApiClient configuration, AudioAPI api, ClientLease lease) {
        super(configuration, api);
        initializeClient(lease);
    }

    /**
     * Creates a Audio client on a live runtime session.
     *
     * @param apiClient the API client
     * @return the Audio client
     */
    public static Audio createClient(ApiClient apiClient) {
        return new AudioImpl(ClientSessions.runtime(apiClient, 640.0, 480.0));
    }

    /**
     * Whether `value` is a `Audio` client.
     *
     * @param value the value to test
     * @return true when the value is a `Audio` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.Audio;
    }

}

class AudioImpl extends Audio {
    AudioImpl(ClientLease lease) {
        super(lease.apiClient(), new AudioAPI(lease.apiClient()), lease);
    }
}
